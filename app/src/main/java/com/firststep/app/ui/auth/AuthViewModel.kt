package com.firststep.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firststep.app.data.auth.AuthRepository
import com.firststep.app.data.auth.OnboardingAnswers
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface AuthState {
    data object Loading : AuthState
    data object Unauthenticated : AuthState
    data object NeedsOnboarding : AuthState
    data object Authenticated : AuthState
    data class Error(val message: String) : AuthState
}

data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {
    val currentUserEmail: String?
        get() = authRepository.currentUser?.email

    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            authRepository.observeAuthState().collectLatest { user ->
                updateAuthState(user)
            }
        }
    }

    fun signInWithEmail(email: String, password: String) {
        performAuthAction { authRepository.signInWithEmail(email, password) }
    }

    fun createAccount(email: String, password: String) {
        performAuthAction { authRepository.createAccount(email, password) }
    }

    fun signInWithGoogle(idToken: String) {
        performAuthAction { authRepository.signInWithGoogle(idToken) }
    }

    fun saveOnboardingAnswers(answers: OnboardingAnswers) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val user = authRepository.currentUser
                    ?: error("Your session expired. Please sign in again.")
                authRepository.saveOnboardingAnswers(user.uid, answers)
                _authState.value = AuthState.Authenticated
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(errorMessage = exception.message ?: "Could not save your answers.")
                }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun retryAuthState() {
        viewModelScope.launch {
            updateAuthState(authRepository.currentUser)
        }
    }

    fun signOut() {
        authRepository.signOut()
        _uiState.value = AuthUiState()
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun performAuthAction(action: suspend () -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                action()
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(errorMessage = exception.message ?: "Authentication failed.")
                }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    private suspend fun updateAuthState(user: FirebaseUser?) {
        if (user == null) {
            _authState.value = AuthState.Unauthenticated
            return
        }

        _authState.value = AuthState.Loading
        try {
            _authState.value = if (authRepository.hasCompletedOnboarding(user.uid)) {
                AuthState.Authenticated
            } else {
                AuthState.NeedsOnboarding
            }
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            _authState.value = AuthState.Error(
                exception.message ?: "Could not load your profile. Check your connection and retry."
            )
        }
    }
}
