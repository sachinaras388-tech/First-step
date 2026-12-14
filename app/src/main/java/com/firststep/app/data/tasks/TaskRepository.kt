package com.firststep.app.data.tasks

import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import retrofit2.http.Body
import retrofit2.http.POST
import javax.inject.Inject
import javax.inject.Singleton

data class SubmissionCheckRequest(
    val taskDescription: String,
    val submission: String
)

data class SubmissionCheckResponse(
    val pass: Boolean,
    val reason: String
)

interface SubmissionQualityApi {
    @POST("api/check-submission")
    suspend fun checkSubmission(@Body request: SubmissionCheckRequest): SubmissionCheckResponse
}

interface TaskRepository {
    val currentUserId: String?

    fun observeOpenTasks(): Flow<List<Task>>
    fun observeCachedOpenTasks(): Flow<List<Task>>
    suspend fun cacheOpenTasks(tasks: List<Task>)
    fun observeMyTasks(uid: String): Flow<List<Task>>
    suspend fun getTask(taskId: String): Task?
    suspend fun createTask(task: Task): Task
    suspend fun acceptTask(taskId: String, uid: String): Task
    suspend fun checkSubmission(
        taskDescription: String,
        submission: String
    ): SubmissionCheckResponse
    suspend fun submitTask(
        taskId: String,
        uid: String,
        answer: String,
        qualityCheckPassed: Boolean
    ): Task
    suspend fun completeTask(taskId: String, uid: String): Task
}

@Singleton
class FirestoreTaskRepository @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val firebaseAuth: FirebaseAuth,
    private val qualityApi: SubmissionQualityApi,
    private val taskCacheDao: TaskCacheDao
) : TaskRepository {
    override val currentUserId: String?
        get() = firebaseAuth.currentUser?.uid

    override fun observeOpenTasks(): Flow<List<Task>> =
        observeTasks(firestore.collection(TASKS).whereEqualTo("status", TaskStatus.OPEN))

    override fun observeCachedOpenTasks(): Flow<List<Task>> =
        taskCacheDao.observeOpenTasks().map { entities -> entities.map(TaskCacheEntity::toTask) }

    override suspend fun cacheOpenTasks(tasks: List<Task>) {
        taskCacheDao.replaceOpenTasks(tasks.map(TaskCacheEntity::fromTask))
    }

    override fun observeMyTasks(uid: String): Flow<List<Task>> =
        observeTasks(firestore.collection(TASKS).whereEqualTo("acceptedBy", uid))

    override suspend fun getTask(taskId: String): Task? =
        taskDocument(taskId).get().await().toObject(Task::class.java)

    override suspend fun createTask(task: Task): Task {
        val user = firebaseAuth.currentUser
            ?: throw IllegalStateException("Sign in before posting a task.")
        val document = firestore.collection(TASKS).document()
        val savedTask = task.copy(
            id = document.id,
            postedBy = user.uid,
            postedByName = user.displayName
                ?: user.email?.substringBefore("@")
                ?: "FirstStep member",
            acceptedBy = null,
            status = TaskStatus.OPEN,
            createdAt = Timestamp.now()
        )
        document.set(savedTask).await()
        return savedTask
    }

    override suspend fun acceptTask(taskId: String, uid: String): Task =
        firestore.runTransaction { transaction ->
            val reference = taskDocument(taskId)
            val current = transaction.get(reference).toObject(Task::class.java)
                ?: throw IllegalStateException("This task is no longer available.")
            check(current.status == TaskStatus.OPEN) { "This task has already been accepted." }
            check(current.postedBy != uid) { "You can't accept a task you posted." }
            transaction.update(
                reference,
                mapOf(
                    "acceptedBy" to uid,
                    "status" to TaskStatus.ACCEPTED
                )
            )
            current.copy(acceptedBy = uid, status = TaskStatus.ACCEPTED)
        }.await()

    override suspend fun checkSubmission(
        taskDescription: String,
        submission: String
    ): SubmissionCheckResponse =
        qualityApi.checkSubmission(
            SubmissionCheckRequest(taskDescription, submission)
        )

    override suspend fun submitTask(
        taskId: String,
        uid: String,
        answer: String,
        qualityCheckPassed: Boolean
    ): Task = firestore.runTransaction { transaction ->
        val reference = taskDocument(taskId)
        val current = transaction.get(reference).toObject(Task::class.java)
            ?: throw IllegalStateException("This task could not be found.")
        check(current.acceptedBy == uid) { "Only the person who accepted this task can submit it." }
        check(current.status == TaskStatus.ACCEPTED) { "This task is no longer accepting submissions." }
        transaction.update(
            reference,
            mapOf(
                "status" to TaskStatus.SUBMITTED,
                "submittedAnswer" to answer,
                "qualityCheckPassed" to qualityCheckPassed
            )
        )
        current.copy(
            status = TaskStatus.SUBMITTED,
            submittedAnswer = answer,
            qualityCheckPassed = qualityCheckPassed
        )
    }.await()

    override suspend fun completeTask(taskId: String, uid: String): Task =
        firestore.runTransaction { transaction ->
            val reference = taskDocument(taskId)
            val current = transaction.get(reference).toObject(Task::class.java)
                ?: throw IllegalStateException("This task could not be found.")
            check(current.acceptedBy == uid) { "Only the person working on this task can complete it." }
            check(current.status == TaskStatus.SUBMITTED) { "Submit the task before marking it complete." }
            val completedAt = Timestamp.now()
            transaction.update(
                reference,
                mapOf(
                    "status" to TaskStatus.COMPLETED,
                    "completedAt" to completedAt
                )
            )
            current.copy(status = TaskStatus.COMPLETED, completedAt = completedAt)
        }.await()

    private fun observeTasks(query: Query): Flow<List<Task>> = callbackFlow {
        val registration: ListenerRegistration = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
            } else if (snapshot != null) {
                trySend(snapshot.documents.mapNotNull { document ->
                    document.toObject(Task::class.java)
                })
            }
        }
        awaitClose { registration.remove() }
    }

    private fun taskDocument(taskId: String) =
        firestore.collection(TASKS).document(taskId)

    private companion object {
        const val TASKS = "tasks"
    }
}
