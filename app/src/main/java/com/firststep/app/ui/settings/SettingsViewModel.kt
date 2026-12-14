package com.firststep.app.ui.settings

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.firststep.app.data.settings.UserProfileSettings
import com.firststep.app.data.settings.UserSettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val profile: UserProfileSettings = UserProfileSettings(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val isDeletingAccount: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: UserSettingsRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun loadSettings() {
        if (_uiState.value.isLoading || _uiState.value.isSaving) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val settings = repository.loadSettings()
                _uiState.update { it.copy(profile = settings, isLoading = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message ?: "Couldn't load your settings."
                    )
                }
            }
        }
    }

    fun saveProfile(name: String, skills: List<String>, avatarUri: Uri?) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                val profile = repository.saveProfile(name, skills, avatarUri)
                _uiState.update { it.copy(profile = profile, isSaving = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(isSaving = false, errorMessage = exception.message ?: "Couldn't save your profile.")
                }
            }
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                repository.setNotificationsEnabled(enabled)
                _uiState.update {
                    it.copy(
                        profile = it.profile.copy(notificationsEnabled = enabled),
                        isSaving = false
                    )
                }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't update notifications."
                    )
                }
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            try {
                repository.signOut()
                _uiState.update { it.copy(isSaving = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = exception.message ?: "Couldn't sign out."
                    )
                }
            }
        }
    }

    fun deleteAccount() {
        viewModelScope.launch {
            _uiState.update { it.copy(isDeletingAccount = true, errorMessage = null) }
            try {
                repository.deleteAccount()
                _uiState.update { it.copy(isDeletingAccount = false) }
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isDeletingAccount = false,
                        errorMessage = exception.message
                            ?: "Couldn't delete your account. Sign in again and retry."
                    )
                }
            }
        }
    }

    fun showNotificationPermissionError() {
        _uiState.update {
            it.copy(errorMessage = "Allow notifications in Android settings to receive updates.")
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
