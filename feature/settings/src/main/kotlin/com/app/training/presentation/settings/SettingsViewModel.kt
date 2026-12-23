package com.app.training.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.usecase.DeleteCustomExerciseUseCase
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.SaveCustomExerciseUseCase
import com.app.training.domain.usecase.SaveSettingsUseCase
import com.app.training.domain.usecase.ToggleExerciseUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val saveSettingsUseCase: SaveSettingsUseCase,
    getExercisesUseCase: GetExercisesUseCase,
    private val saveCustomExerciseUseCase: SaveCustomExerciseUseCase,
    private val toggleExerciseUseCase: ToggleExerciseUseCase,
    private val deleteCustomExerciseUseCase: DeleteCustomExerciseUseCase,
    getReminderSettingsUseCase: GetReminderSettingsUseCase,
    private val updateReminderSettingsUseCase: UpdateReminderSettingsUseCase
) : ViewModel() {

    private val _settingsState = MutableStateFlow(WorkoutSettings())
    val settingsState: StateFlow<WorkoutSettings> = _settingsState.asStateFlow()

    val exercisesState: StateFlow<List<CustomExercise>> = getExercisesUseCase.getAll()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val reminderSettingsState: StateFlow<ReminderSettings> = getReminderSettingsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ReminderSettings()
        )

    init {
        viewModelScope.launch {
            getSettingsUseCase().collectLatest { settings ->
                _settingsState.value = settings
            }
        }
    }

    fun updateWorkInterval(seconds: Int) {
        _settingsState.update { it.copy(workIntervalSec = seconds.coerceIn(10, 300)) }
    }

    fun updateRestInterval(seconds: Int) {
        _settingsState.update { it.copy(restIntervalSec = seconds.coerceIn(10, 300)) }
    }

    fun updateTotalSets(sets: Int) {
        _settingsState.update { it.copy(totalSets = sets.coerceIn(1, 50)) }
    }

    fun toggleExercise(id: Long, isEnabled: Boolean) {
        viewModelScope.launch {
            toggleExerciseUseCase(id, isEnabled)
        }
    }

    fun updateExerciseTarget(id: Long, newTarget: Int) {
        viewModelScope.launch {
            saveCustomExerciseUseCase.updateTarget(id, newTarget.coerceAtLeast(1))
        }
    }

    fun deleteExercise(id: Long) {
        viewModelScope.launch {
            deleteCustomExerciseUseCase(id)
        }
    }

    fun addCustomExercise(name: String, isRepetitions: Boolean, targetValue: Int) {
        if (name.isBlank()) return
        viewModelScope.launch {
            saveCustomExerciseUseCase(
                CustomExercise(
                    name = name.trim(),
                    isRepetitions = isRepetitions,
                    targetValue = targetValue.coerceAtLeast(1),
                    isEnabled = true,
                    isDefault = false
                )
            )
        }
    }

    fun updateReminderSettings(frequency: ReminderFrequency, hour: Int, minute: Int) {
        viewModelScope.launch {
            updateReminderSettingsUseCase(
                ReminderSettings(
                    frequency = frequency,
                    hour = hour,
                    minute = minute
                )
            )
        }
    }

    fun saveSettings() {
        viewModelScope.launch {
            saveSettingsUseCase(_settingsState.value)
        }
    }
}
