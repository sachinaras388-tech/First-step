package com.firststep.app.ui.unboxing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firststep.app.data.analytics.AnalyticsTracker
import com.firststep.app.data.unboxing.AiTaskRepository
import com.firststep.app.data.unboxing.MiniTask
import com.firststep.app.data.unboxing.Role
import com.firststep.app.data.unboxing.TaskEvaluation
import com.firststep.app.data.unboxing.UserSkillLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UnboxingUiState(
    val selectedRole: Role? = null,
    val skillLevel: UserSkillLevel = UserSkillLevel.BEGINNER,
    val task: MiniTask? = null,
    val evaluation: TaskEvaluation? = null,
    val remainingSeconds: Int = 0,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class UnboxingViewModel @Inject constructor(
    private val repository: AiTaskRepository,
    private val analyticsTracker: AnalyticsTracker
) : ViewModel() {
    private val _uiState = MutableStateFlow(UnboxingUiState())
    val uiState: StateFlow<UnboxingUiState> = _uiState.asStateFlow()
    private var timerJob: Job? = null

    fun setSkillLevel(skillLevel: UserSkillLevel) {
        _uiState.update { it.copy(skillLevel = skillLevel) }
    }

    fun generateTask(role: Role) {
        timerJob?.cancel()
        viewModelScope.launch {
            val skillLevel = _uiState.value.skillLevel
            _uiState.update {
                it.copy(
                    selectedRole = role,
                    task = null,
                    evaluation = null,
                    remainingSeconds = 0,
                    isLoading = true,
                    errorMessage = null
                )
            }
            try {
                val task = repository.generateTask(role, skillLevel)
                require(task.title.isNotBlank()) { "The generated task has no title." }
                require(task.timeLimitMinutes > 0) { "The generated task has an invalid time limit." }
                _uiState.update {
                    it.copy(
                        task = task,
                        remainingSeconds = task.timeLimitMinutes * 60,
                        isLoading = false
                    )
                }
                startTimer()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Couldn't generate a task. Try again."
                    )
                }
            }
        }
    }

    fun submitAnswer(answer: String) {
        val state = _uiState.value
        val role = state.selectedRole ?: return
        val task = state.task ?: return
        if (answer.isBlank() || state.isLoading) return

        timerJob?.cancel()
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val evaluation = repository.evaluateTask(role, task, answer.trim())
                analyticsTracker.logEvent(
                    "unboxing_completed",
                    mapOf("role" to role.title)
                )
                _uiState.update {
                    it.copy(evaluation = evaluation, isLoading = false)
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Couldn't evaluate your answer. Try again."
                    )
                }
                startTimer()
            }
        }
    }

    fun clearSession() {
        timerJob?.cancel()
        _uiState.value = UnboxingUiState(skillLevel = _uiState.value.skillLevel)
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingSeconds > 0 && _uiState.value.evaluation == null) {
                delay(1_000)
                _uiState.update { current ->
                    current.copy(remainingSeconds = (current.remainingSeconds - 1).coerceAtLeast(0))
                }
            }
        }
    }
}
