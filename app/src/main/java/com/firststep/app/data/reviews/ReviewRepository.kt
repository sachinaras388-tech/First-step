package com.firststep.app.data.reviews

import android.content.Context
import android.net.Uri
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageMetadata
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import java.io.IOException
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

interface ReviewRepository {
    val currentUserId: String?

    fun observeReviews(): Flow<List<ReviewPost>>
    fun observeRoasts(postId: String): Flow<List<Roast>>
    suspend fun getReview(postId: String): ReviewPost?
    suspend fun hasUpvoted(postId: String, uid: String): Boolean
    suspend fun createReview(
        contentText: String,
        reviewRequest: String,
        imageUri: Uri?
    ): ReviewPost
    suspend fun addRoast(postId: String, message: String)
    suspend fun upvote(postId: String, uid: String): Boolean
    suspend fun markHelpful(postId: String, uid: String)
}

@Singleton
class FirestoreReviewRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val firebaseAuth: FirebaseAuth,
    private val storage: FirebaseStorage,
    @ApplicationContext private val context: Context
) : ReviewRepository {
    override val currentUserId: String?
        get() = firebaseAuth.currentUser?.uid

    override fun observeReviews(): Flow<List<ReviewPost>> =
        observeReviewQuery(
            firestore.collection(REVIEWS)
                .orderBy("createdAt", Query.Direction.DESCENDING)
        )

    override fun observeRoasts(postId: String): Flow<List<Roast>> = callbackFlow {
        val registration: ListenerRegistration = reviewDocument(postId)
            .collection(ROASTS)
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                } else if (snapshot != null) {
                    trySend(snapshot.documents.mapNotNull { document ->
                        document.toObject(Roast::class.java)
                    })
                }
            }
        awaitClose { registration.remove() }
    }

    override suspend fun getReview(postId: String): ReviewPost? =
        reviewDocument(postId).get().await().toObject(ReviewPost::class.java)

    override suspend fun hasUpvoted(postId: String, uid: String): Boolean =
        reviewDocument(postId).collection(UPVOTES).document(uid).get().await().exists()

    override suspend fun createReview(
        contentText: String,
        reviewRequest: String,
        imageUri: Uri?
    ): ReviewPost {
        val uid = currentUserId
            ?: throw IllegalStateException("Sign in to ask for a review.")
        val document = firestore.collection(REVIEWS).document()
        var imageUrl: String? = null

        if (imageUri != null) {
            val contentType = context.contentResolver.getType(imageUri)
                ?: throw IOException("The selected image type could not be determined.")
            if (!contentType.startsWith("image/")) {
                throw IOException("Choose an image file to post for review.")
            }
            val imageReference = storage.reference
                .child(REVIEWS)
                .child(document.id)
                .child("${UUID.randomUUID()}")
            val input = context.contentResolver.openInputStream(imageUri)
                ?: throw IOException("Couldn't open the selected image.")
            val metadata = StorageMetadata.Builder()
                .setContentType(contentType)
                .setCustomMetadata("authorUid", uid)
                .build()
            input.use { imageReference.putStream(it, metadata).await() }
            imageUrl = imageReference.downloadUrl.await().toString()
        }

        val review = ReviewPost(
            id = document.id,
            contentText = contentText.trim(),
            reviewRequest = reviewRequest.trim(),
            imageUrl = imageUrl,
            authorUid = uid,
            createdAt = Timestamp.now()
        )
        document.set(review).await()
        return review
    }

    override suspend fun addRoast(postId: String, message: String) {
        val uid = currentUserId
            ?: throw IllegalStateException("Sign in to leave a roast.")
        val veteran = hasVerifiedVeteranBadge(uid)
        val reviewReference = reviewDocument(postId)
        val roastReference = reviewReference.collection(ROASTS).document()
        val authorReference = reviewReference.collection(ROAST_AUTHORS)
            .document(roastReference.id)
        val roast = Roast(
            message = message.trim(),
            isVeteran = veteran,
            createdAt = Timestamp.now()
        )

        firestore.runTransaction { transaction ->
            val reviewSnapshot = transaction.get(reviewReference)
            check(reviewSnapshot.exists()) { "This review post is no longer available." }
            check(reviewSnapshot.getString("authorUid") != uid) {
                "You can't roast your own review post."
            }
            transaction.set(roastReference, roast)
            transaction.set(
                authorReference,
                mapOf("uid" to uid, "createdAt" to Timestamp.now())
            )
            transaction.update(
                reviewReference,
                mapOf(
                    "roastCount" to FieldValue.increment(1),
                    "lastRoastId" to roastReference.id
                )
            )
        }.await()
    }

    override suspend fun upvote(postId: String, uid: String): Boolean {
        val reviewReference = reviewDocument(postId)
        val voteReference = reviewReference.collection(UPVOTES).document(uid)
        return firestore.runTransaction { transaction ->
            val reviewSnapshot = transaction.get(reviewReference)
            check(reviewSnapshot.exists()) { "This review post is no longer available." }
            check(reviewSnapshot.getString("authorUid") != uid) {
                "You can't upvote your own review post."
            }
            val voteSnapshot = transaction.get(voteReference)
            if (voteSnapshot.exists()) {
                false
            } else {
                transaction.set(voteReference, mapOf("createdAt" to Timestamp.now()))
                transaction.update(reviewReference, "upvotes", FieldValue.increment(1))
                true
            }
        }.await()
    }

    override suspend fun markHelpful(postId: String, uid: String) {
        val reviewReference = reviewDocument(postId)
        firestore.runTransaction { transaction ->
            val reviewSnapshot = transaction.get(reviewReference)
            check(reviewSnapshot.exists()) { "This review post is no longer available." }
            check(reviewSnapshot.getString("authorUid") == uid) {
                "Only the person who posted this review can mark it helpful."
            }
            check((reviewSnapshot.getLong("roastCount") ?: 0L) > 0L) {
                "Wait for feedback before marking this post helpful."
            }
            transaction.update(reviewReference, "helpful", true)
        }.await()
    }

    private suspend fun hasVerifiedVeteranBadge(uid: String): Boolean {
        val userDocument = firestore.collection(USERS).document(uid).get().await()
        if (yearsExperience(userDocument.get("yearsExperience")) >= VETERAN_EXPERIENCE_YEARS) {
            return true
        }
        val profileMap = userDocument.get("profile") as? Map<*, *>
        if (yearsExperience(profileMap?.get("yearsExperience")) >= VETERAN_EXPERIENCE_YEARS) {
            return true
        }

        val profileCollection = firestore.collection(USERS).document(uid).collection(PROFILE)
        for (profileDocumentId in PROFILE_DOCUMENT_IDS) {
            val profileDocument = profileCollection.document(profileDocumentId).get().await()
            if (
                yearsExperience(profileDocument.get("yearsExperience")) >=
                VETERAN_EXPERIENCE_YEARS
            ) {
                return true
            }
        }
        return false
    }

    private fun yearsExperience(value: Any?): Double =
        (value as? Number)?.toDouble() ?: 0.0

    private fun observeReviewQuery(query: Query): Flow<List<ReviewPost>> = callbackFlow {
        val registration = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
            } else if (snapshot != null) {
                trySend(snapshot.documents.mapNotNull { document ->
                    document.toObject(ReviewPost::class.java)
                })
            }
        }
        awaitClose { registration.remove() }
    }

    private fun reviewDocument(postId: String) =
        firestore.collection(REVIEWS).document(postId)

    private companion object {
        const val REVIEWS = "reviews"
        const val ROASTS = "roasts"
        const val ROAST_AUTHORS = "roastAuthors"
        const val UPVOTES = "upvotes"
        const val USERS = "users"
        const val PROFILE = "profile"
        const val VETERAN_EXPERIENCE_YEARS = 2.0
        val PROFILE_DOCUMENT_IDS = listOf("answers", "profile")
    }
}
