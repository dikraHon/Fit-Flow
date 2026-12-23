package com.app.training.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.SaveUserNameUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class OnboardingUiState(
    val name: String = "",
    val isCheckingProfile: Boolean = true,
    val isSaving: Boolean = false
) {
    val canContinue: Boolean
        get() = name.isNotBlank() && !isSaving
}

sealed interface OnboardingEvent {
    data object NavigateToMainMenu : OnboardingEvent
}

class OnboardingViewModel(
    private val getUserProfileUseCase: GetUserProfileUseCase,
    private val saveUserNameUseCase: SaveUserNameUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<OnboardingEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<OnboardingEvent> = _events.asSharedFlow()

    init {
        viewModelScope.launch {
            val profile = getUserProfileUseCase().first()
            if (profile.isRegistered) {
                _events.emit(OnboardingEvent.NavigateToMainMenu)
            } else {
                _uiState.update { it.copy(isCheckingProfile = false) }
            }
        }
    }

    fun onNameChanged(newName: String) {
        _uiState.update { it.copy(name = newName) }
    }

    fun onContinueClicked() {
        val currentName = _uiState.value.name.trim()
        if (currentName.isEmpty() || _uiState.value.isSaving) return

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            saveUserNameUseCase(currentName)
            _uiState.update { it.copy(isSaving = false) }
            _events.emit(OnboardingEvent.NavigateToMainMenu)
        }
    }
}
