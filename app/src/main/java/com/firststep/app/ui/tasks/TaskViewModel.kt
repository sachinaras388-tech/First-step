package com.firststep.app.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firststep.app.data.tasks.Task
import com.firststep.app.data.tasks.TaskCategories
import com.firststep.app.data.tasks.TaskRepository
import com.firststep.app.data.tasks.TaskStatus
import com.firststep.app.data.analytics.AnalyticsTracker
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TaskUiState(
    val openTasks: List<Task> = emptyList(),
    val myTasks: List<Task> = emptyList(),
    val selectedTask: Task? = null,
    val currentUserId: String? = null,
    val isBoardLoading: Boolean = true,
    val isMyTasksLoading: Boolean = true,
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val postedTaskId: String? = null,
    val qualityWarningReason: String? = null,
    val pendingSubmission: String? = null
)

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val repository: TaskRepository,
    private val analyticsTracker: AnalyticsTracker
) : ViewModel() {
    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()
    private var openTasksJob: Job? = null
    private var cachedTasksJob: Job? = null
    private var myTasksJob: Job? = null

    fun startObservingTasks(forceRefresh: Boolean = false) {
        val uid = repository.currentUserId
        if (uid == null) {
            _uiState.update {
                it.copy(
                    isBoardLoading = false,
                    isMyTasksLoading = false,
                    errorMessage = "Sign in to browse marketplace tasks."
                )
            }
            return
        }
        if (!forceRefresh && _uiState.value.currentUserId == uid && openTasksJob?.isActive == true) {
            return
        }

        openTasksJob?.cancel()
        cachedTasksJob?.cancel()
        myTasksJob?.cancel()
        _uiState.update {
            it.copy(
                currentUserId = uid,
                isBoardLoading = true,
                isMyTasksLoading = true,
                errorMessage = null
            )
        }

        cachedTasksJob = viewModelScope.launch {
            repository.observeCachedOpenTasks()
                .catch { exception ->
                    _uiState.update {
                        it.copy(errorMessage = exception.message ?: "Couldn't read cached tasks.")
                    }
                }
                .collect { tasks ->
                    if (tasks.isNotEmpty() && _uiState.value.openTasks.isEmpty()) {
                        _uiState.update {
                            it.copy(
                                openTasks = tasks,
                                isBoardLoading = false
                            )
                        }
                    }
                }
        }

        openTasksJob = viewModelScope.launch {
            repository.observeOpenTasks()
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isBoardLoading = false,
                            errorMessage = exception.message ?: "Couldn't load the task board."
                        )
                    }
                }
                .collect { tasks ->
                    _uiState.update {
                        it.copy(
                            openTasks = tasks.sortedByDescending { task ->
                                task.createdAt?.toDate()?.time ?: 0L
                            },
                            isBoardLoading = false
                        )
                    }
                    try {
                        repository.cacheOpenTasks(tasks)
                    } catch (exception: CancellationException) {
                        throw exception
                    } catch (exception: Exception) {
                        _uiState.update {
                            it.copy(errorMessage = exception.message ?: "Couldn't save the task cache.")
                        }
                    }
                }
        }

        myTasksJob = viewModelScope.launch {
            repository.observeMyTasks(uid)
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isMyTasksLoading = false,
                            errorMessage = exception.message ?: "Couldn't load your tasks."
                        )
                    }
                }
                .collect { tasks ->
                    _uiState.update {
                        it.copy(
                            myTasks = tasks.sortedByDescending { task ->
                                task.createdAt?.toDate()?.time ?: 0L
                            },
                            isMyTasksLoading = false
                        )
                    }
                }
        }
    }

    fun retryLoading() = startObservingTasks(forceRefresh = true)

    fun stopObservingTasks() {
        openTasksJob?.cancel()
        cachedTasksJob?.cancel()
        myTasksJob?.cancel()
        openTasksJob = null
        cachedTasksJob = null
        myTasksJob = null
        _uiState.value = TaskUiState(
            isBoardLoading = false,
            isMyTasksLoading = false
        )
    }

    fun loadTask(taskId: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(selectedTask = null, isSaving = true, errorMessage = null) }
            try {
                val task = repository.getTask(taskId)
                    ?: throw IllegalStateException("This task could not be found.")
                _uiState.update { it.copy(selectedTask = task, isSaving = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't load this task."
                    )
                }
            }
        }
    }

    fun createTask(
        title: String,
        description: String,
        budgetText: String,
        currency: String,
        timeEstimateText: String,
        deadline: String,
        category: String
    ) {
        val budget = budgetText.toDoubleOrNull()
        val timeEstimate = timeEstimateText.toIntOrNull()
        val validationError = when {
            title.trim().length < 3 -> "Add a task title with at least 3 characters."
            description.trim().length < 10 -> "Add a little more detail to the description."
            budget == null || !budget.isFinite() || budget <= 0.0 ->
                "Enter a budget greater than zero."
            currency !in setOf("INR", "USD") -> "Choose a supported currency."
            timeEstimate == null || timeEstimate <= 0 ->
                "Enter a time estimate greater than zero."
            category !in TaskCategories.all -> "Choose a task category."
            else -> try {
                if (LocalDate.parse(deadline).isBefore(LocalDate.now())) {
                    "Choose today or a future date for the deadline."
                } else {
                    null
                }
            } catch (_: Exception) {
                "Enter the deadline as YYYY-MM-DD."
            }
        }
        if (validationError != null) {
            _uiState.update { it.copy(errorMessage = validationError) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null, postedTaskId = null) }
            try {
                val createdTask = repository.createTask(
                    Task(
                        title = title.trim(),
                        description = description.trim(),
                        budget = budget!!,
                        currency = currency,
                        timeEstimateMinutes = timeEstimate!!,
                        deadline = deadline,
                        category = category,
                        status = TaskStatus.OPEN
                    )
                )
                _uiState.update {
                    it.copy(isSaving = false, postedTaskId = createdTask.id)
                }
                analyticsTracker.logEvent(
                    "task_posted",
                    mapOf("category" to createdTask.category)
                )
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't post the task."
                    )
                }
            }
        }
    }

    fun clearPostedTaskId() {
        _uiState.update { it.copy(postedTaskId = null) }
    }

    fun loadTaskForDetails(task: Task) {
        _uiState.update { it.copy(selectedTask = task, errorMessage = null) }
    }

    fun acceptSelectedTask() {
        val task = _uiState.value.selectedTask ?: return
        val uid = _uiState.value.currentUserId ?: repository.currentUserId
        if (uid == null) {
            _uiState.update { it.copy(errorMessage = "Sign in to accept this task.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                val acceptedTask = repository.acceptTask(task.id, uid)
                _uiState.update { it.copy(selectedTask = acceptedTask, isSaving = false) }
                analyticsTracker.logEvent(
                    "task_accepted",
                    mapOf("category" to acceptedTask.category)
                )
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't accept this task."
                    )
                }
            }
        }
    }

    fun submitAnswer(answer: String) {
        val state = _uiState.value
        val task = state.selectedTask ?: return
        val uid = state.currentUserId ?: repository.currentUserId
        if (uid == null) {
            _uiState.update { it.copy(errorMessage = "Your session expired. Sign in again.") }
            return
        }
        if (answer.isBlank() || state.isSaving) return

        viewModelScope.launch {
            _uiState.update {
                it.copy(isSaving = true, errorMessage = null, qualityWarningReason = null)
            }
            try {
                val qualityCheck = repository.checkSubmission(task.description, answer.trim())
                if (!qualityCheck.pass) {
                    _uiState.update {
                        it.copy(
                            isSaving = false,
                            qualityWarningReason = qualityCheck.reason.ifBlank {
                                "The submission may need more detail."
                            },
                            pendingSubmission = answer.trim()
                        )
                    }
                } else {
                    persistSubmission(task.id, uid, answer.trim(), qualityCheckPassed = true)
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't check your submission."
                    )
                }
            }
        }
    }

    fun confirmLowQualitySubmission() {
        val state = _uiState.value
        val task = state.selectedTask ?: return
        val answer = state.pendingSubmission ?: return
        if (state.qualityWarningReason == null) return
        val uid = state.currentUserId ?: repository.currentUserId
        if (uid == null) {
            _uiState.update { it.copy(errorMessage = "Your session expired. Sign in again.") }
            return
        }

        viewModelScope.launch {
            persistSubmission(task.id, uid, answer, qualityCheckPassed = false)
        }
    }

    fun cancelLowQualitySubmission() {
        _uiState.update {
            it.copy(
                qualityWarningReason = null,
                pendingSubmission = null,
                errorMessage = null
            )
        }
    }

    fun markTaskCompleted() {
        val task = _uiState.value.selectedTask ?: return
        val uid = _uiState.value.currentUserId ?: repository.currentUserId
        if (uid == null) {
            _uiState.update { it.copy(errorMessage = "Your session expired. Sign in again.") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                val completed = repository.completeTask(task.id, uid)
                _uiState.update { it.copy(selectedTask = completed, isSaving = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't complete this task."
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private suspend fun persistSubmission(
        taskId: String,
        uid: String,
        answer: String,
        qualityCheckPassed: Boolean
    ) {
        _uiState.update {
            it.copy(
                isSaving = true,
                errorMessage = null,
                qualityWarningReason = null,
                pendingSubmission = null
            )
        }
        try {
            val submittedTask = repository.submitTask(
                taskId,
                uid,
                answer,
                qualityCheckPassed
            )
            _uiState.update { it.copy(selectedTask = submittedTask, isSaving = false) }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            _uiState.update {
                it.copy(
                    isSaving = false,
                    errorMessage = exception.message ?: "Couldn't submit this task."
                )
            }
        }
    }

}
