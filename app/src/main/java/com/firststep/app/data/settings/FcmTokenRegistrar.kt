package com.firststep.app.data.settings

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import java.security.MessageDigest
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FcmTokenRegistrar @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val messaging: FirebaseMessaging
) {
    suspend fun registerCurrentUser() {
        val uid = auth.currentUser?.uid ?: return
        saveToken(firestore, uid, messaging.token.await())
    }

    suspend fun registerTokenForCurrentUser(token: String) {
        val uid = auth.currentUser?.uid ?: return
        saveToken(firestore, uid, token)
    }

    suspend fun unregisterCurrentUser() {
        val uid = auth.currentUser?.uid ?: return
        val token = messaging.token.await()
        val tokenId = tokenId(token)
        firestore.collection("users")
            .document(uid)
            .collection("devices")
            .document(tokenId)
            .delete()
            .await()
    }

    companion object {
        suspend fun saveToken(firestore: FirebaseFirestore, uid: String, token: String) {
            firestore.collection("users")
                .document(uid)
                .collection("devices")
                .document(tokenId(token))
                .set(
                    mapOf(
                        "token" to token,
                        "enabled" to true,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
        }

        private fun tokenId(token: String): String =
            MessageDigest.getInstance("SHA-256")
                .digest(token.toByteArray())
                .joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
    }
}
