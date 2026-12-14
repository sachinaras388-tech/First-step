const { initializeApp } = require("firebase-admin/app");
const { FieldValue, getFirestore } = require("firebase-admin/firestore");
const { getAuth } = require("firebase-admin/auth");
const { getMessaging } = require("firebase-admin/messaging");
const { getStorage } = require("firebase-admin/storage");
const { setGlobalOptions } = require("firebase-functions/v2");
const { onDocumentCreated, onDocumentUpdated } = require("firebase-functions/v2/firestore");
const { HttpsError, onCall } = require("firebase-functions/v2/https");

initializeApp();
setGlobalOptions({ region: "us-central1", maxInstances: 10 });

const db = getFirestore();

exports.notifyTaskEvents = onDocumentUpdated("tasks/{taskId}", async (event) => {
  const before = event.data.before.data();
  const after = event.data.after.data();
  if (!before || !after) return;

  if (before.status === "open" && after.status === "accepted" && after.postedBy) {
    await sendToUser(after.postedBy, {
      title: "Your task got picked up ✨",
      body: `Someone accepted “${after.title || "your task"}”.`,
      data: { kind: "task_accepted", taskId: event.params.taskId },
    });
  }

  if (before.status === "submitted" && after.status === "completed" && after.acceptedBy) {
    await sendToUser(after.acceptedBy, {
      title: "Mock payment released 🎉",
      body: `“${after.title || "Your task"}” was marked complete. This is a mock release event.`,
      data: { kind: "payment_released_mock", taskId: event.params.taskId },
    });
  }
});

exports.notifyNewRoast = onDocumentCreated(
  "reviews/{postId}/roasts/{roastId}",
  async (event) => {
    const review = await db.collection("reviews").doc(event.params.postId).get();
    if (!review.exists) return;
    const ownerUid = review.get("authorUid");
    if (!ownerUid || ownerUid === "deleted") return;

    await sendToUser(ownerUid, {
      title: "New portfolio feedback 🥊",
      body: "Someone left feedback on your work.",
      data: { kind: "roast_posted", postId: event.params.postId },
    });
  },
);

exports.deleteAccount = onCall({ timeoutSeconds: 540 }, async (request) => {
  const uid = request.auth?.uid;
  if (!uid) {
    throw new HttpsError("unauthenticated", "Sign in before deleting your account.");
  }

  const authTime = Number(request.auth.token.auth_time);
  const ageSeconds = Date.now() / 1000 - authTime;
  if (!Number.isFinite(authTime) || ageSeconds < 0 || ageSeconds > 10 * 60) {
    throw new HttpsError(
      "failed-precondition",
      "For security, sign out and sign in again before deleting your account.",
    );
  }

  await anonymizeAuthoredContent(uid);
  await db.recursiveDelete(db.collection("users").doc(uid));
  await getStorage().bucket().deleteFiles({ prefix: `users/${uid}/avatar/` });
  await getAuth().deleteUser(uid);
  return { deleted: true };
});

async function sendToUser(uid, { title, body, data }) {
  const userRef = db.collection("users").doc(uid);
  const settings = await userRef.collection("profile").doc("settings").get();
  if (settings.get("notificationsEnabled") !== true) return;

  const devices = await userRef.collection("devices").where("enabled", "==", true).get();
  const activeTokens = devices.docs
    .map((device) => ({ ref: device.ref, token: device.get("token") }))
    .filter((device) => typeof device.token === "string" && device.token.length > 0);

  for (let offset = 0; offset < activeTokens.length; offset += 500) {
    const chunk = activeTokens.slice(offset, offset + 500);
    const response = await getMessaging().sendEachForMulticast({
      tokens: chunk.map((device) => device.token),
      notification: { title, body },
      data,
      android: {
        priority: "high",
        notification: { channelId: "firststep_updates" },
      },
    });
    const staleTokens = [];
    response.responses.forEach((result, index) => {
      const code = result.error?.code;
      if (
        code === "messaging/registration-token-not-registered" ||
        code === "messaging/invalid-registration-token"
      ) {
        staleTokens.push(chunk[index].ref.delete());
      } else if (result.error) {
        console.error("FCM delivery failed", { uid, code });
      }
    });
    await Promise.all(staleTokens);
  }
}

async function anonymizeAuthoredContent(uid) {
  const writer = db.bulkWriter();
  try {
    const postedTasks = await db.collection("tasks").where("postedBy", "==", uid).get();
    for (const task of postedTasks.docs) {
      writer.update(task.ref, {
        postedBy: "deleted",
        postedByName: "Deleted member",
      });
    }

    const acceptedTasks = await db.collection("tasks").where("acceptedBy", "==", uid).get();
    for (const task of acceptedTasks.docs) {
      const update = { acceptedBy: FieldValue.delete() };
      if (task.get("status") === "accepted" || task.get("status") === "submitted") {
        update.status = "open";
        update.submittedAnswer = FieldValue.delete();
        update.qualityCheckPassed = FieldValue.delete();
      }
      writer.update(task.ref, update);
    }

    const reviews = await db.collection("reviews").get();
    for (const review of reviews.docs) {
      if (review.get("authorUid") === uid) {
        writer.update(review.ref, { authorUid: "deleted" });
      }
      const voteRef = review.ref.collection("upvotes").doc(uid);
      const vote = await voteRef.get();
      if (vote.exists) {
        writer.delete(voteRef);
        writer.update(review.ref, { upvotes: FieldValue.increment(-1) });
      }
    }

    const roastAuthors = await db.collectionGroup("roastAuthors")
      .where("uid", "==", uid)
      .get();
    for (const author of roastAuthors.docs) {
      writer.delete(author.ref);
    }

    await writer.close();
  } catch (error) {
    await writer.close();
    throw error;
  }
}
