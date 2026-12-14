package com.firststep.app.data.auth

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

data class OnboardingAnswers(
    val interests: List<String>,
    val timePerDayMinutes: Int,
    val goal: String
)

@Singleton
class AuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUser: FirebaseUser?
        get() = firebaseAuth.currentUser

    fun signOut() {
        firebaseAuth.signOut()
    }

    fun observeAuthState(): Flow<FirebaseUser?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            trySend(auth.currentUser)
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    suspend fun signInWithEmail(email: String, password: String) {
        firebaseAuth.signInWithEmailAndPassword(email, password).await()
    }

    suspend fun createAccount(email: String, password: String) {
        firebaseAuth.createUserWithEmailAndPassword(email, password).await()
    }

    suspend fun signInWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        firebaseAuth.signInWithCredential(credential).await()
    }

    suspend fun hasCompletedOnboarding(uid: String): Boolean {
        val answers = profileAnswersDocument(uid).get().await()
        return answers.getBoolean("onboardingComplete") == true
    }

    suspend fun saveOnboardingAnswers(uid: String, answers: OnboardingAnswers) {
        profileAnswersDocument(uid).set(
            mapOf(
                "interests" to answers.interests,
                "timePerDayMinutes" to answers.timePerDayMinutes,
                "goal" to answers.goal,
                "onboardingComplete" to true
            )
        ).await()
    }

    private fun profileAnswersDocument(uid: String) =
        firestore.collection("users")
            .document(uid)
            .collection("profile")
            .document("answers")
}
