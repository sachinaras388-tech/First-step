package com.firststep.app.data.settings

import android.content.Context
import android.net.Uri
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.functions.FirebaseFunctions
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageMetadata
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import java.io.IOException
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

data class UserProfileSettings(
    val name: String = "",
    val avatarUrl: String? = null,
    val skills: List<String> = emptyList(),
    val notificationsEnabled: Boolean = false
)

interface UserSettingsRepository {
    suspend fun loadSettings(): UserProfileSettings
    suspend fun saveProfile(name: String, skills: List<String>, avatarUri: Uri?): UserProfileSettings
    suspend fun setNotificationsEnabled(enabled: Boolean)
    suspend fun deleteAccount()
    suspend fun signOut()
}

@Singleton
class FirebaseUserSettingsRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage,
    private val functions: FirebaseFunctions,
    private val tokenRegistrar: FcmTokenRegistrar,
    @param:ApplicationContext private val context: Context
) : UserSettingsRepository {
    override suspend fun loadSettings(): UserProfileSettings {
        val user = auth.currentUser ?: throw IllegalStateException("Sign in to open settings.")
        val userReference = firestore.collection(USERS).document(user.uid)
        val profile = userReference.collection(PROFILE).document(PUBLIC).get().await()
        val settings = userReference.collection(PROFILE).document(SETTINGS).get().await()
        val skillsValue = profile.get("skills")
        val skills = when {
            skillsValue == null -> emptyList()
            skillsValue is List<*> && skillsValue.all { it is String } ->
                skillsValue.filterIsInstance<String>()
            else -> throw IllegalStateException("Your saved skills are invalid.")
        }
        val notificationsValue = settings.get("notificationsEnabled")
        val notificationsEnabled = when (notificationsValue) {
            null -> false
            is Boolean -> notificationsValue
            else -> throw IllegalStateException("Your notification preference is invalid.")
        }
        return UserProfileSettings(
            name = profile.getString("name") ?: user.displayName.orEmpty(),
            avatarUrl = profile.getString("avatarUrl") ?: user.photoUrl?.toString(),
            skills = skills,
            notificationsEnabled = notificationsEnabled
        )
    }

    override suspend fun saveProfile(
        name: String,
        skills: List<String>,
        avatarUri: Uri?
    ): UserProfileSettings {
        val user = auth.currentUser ?: throw IllegalStateException("Your session expired.")
        val cleanName = name.trim()
        require(cleanName.length in 2..80) { "Your name must be between 2 and 80 characters." }
        require(skills.size <= 12) { "Choose no more than 12 skills." }
        val existingSettings = loadSettings()

        val avatarUrl = if (avatarUri == null) {
            existingSettings.avatarUrl
        } else {
            val contentType = context.contentResolver.getType(avatarUri)
                ?: throw IOException("The selected image type could not be determined.")
            if (!contentType.startsWith("image/")) {
                throw IOException("Choose an image file for your avatar.")
            }
            val reference = storage.reference
                .child(USERS)
                .child(user.uid)
                .child(AVATAR)
                .child("${UUID.randomUUID()}")
            val input = context.contentResolver.openInputStream(avatarUri)
                ?: throw IOException("Couldn't open the selected image.")
            val metadata = StorageMetadata.Builder()
                .setContentType(contentType)
                .setCustomMetadata("ownerUid", user.uid)
                .build()
            input.use { reference.putStream(it, metadata).await() }
            reference.downloadUrl.await().toString()
        }

        user.updateProfile(
            UserProfileChangeRequest.Builder()
                .setDisplayName(cleanName)
                .apply {
                    if (avatarUrl != null) setPhotoUri(Uri.parse(avatarUrl))
                }
                .build()
        ).await()

        val profile = UserProfileSettings(
            name = cleanName,
            avatarUrl = avatarUrl,
            skills = skills.distinct().sorted(),
            notificationsEnabled = existingSettings.notificationsEnabled
        )
        firestore.collection(USERS)
            .document(user.uid)
            .collection(PROFILE)
            .document(PUBLIC)
            .set(
                mapOf(
                    "name" to profile.name,
                    "avatarUrl" to profile.avatarUrl,
                    "skills" to profile.skills
                ),
                SetOptions.merge()
            )
            .await()
        return profile
    }

    override suspend fun setNotificationsEnabled(enabled: Boolean) {
        val user = auth.currentUser ?: throw IllegalStateException("Your session expired.")
        if (enabled) {
            tokenRegistrar.registerCurrentUser()
        }
        firestore.collection(USERS)
            .document(user.uid)
            .collection(PROFILE)
            .document(SETTINGS)
            .set(mapOf(NOTIFICATIONS_ENABLED to enabled), SetOptions.merge())
            .await()
    }

    override suspend fun deleteAccount() {
        if (auth.currentUser == null) throw IllegalStateException("Your session expired.")
        functions.getHttpsCallable(DELETE_ACCOUNT_FUNCTION)
            .call()
            .await()
        auth.signOut()
    }

    override suspend fun signOut() {
        tokenRegistrar.unregisterCurrentUser()
        auth.signOut()
    }

    private companion object {
        const val USERS = "users"
        const val PROFILE = "profile"
        const val PUBLIC = "public"
        const val SETTINGS = "settings"
        const val AVATAR = "avatar"
        const val NOTIFICATIONS_ENABLED = "notificationsEnabled"
        const val DELETE_ACCOUNT_FUNCTION = "deleteAccount"
    }
}
