package com.app.training.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.usecase.DeleteCustomExerciseUseCase
import com.app.training.domain.usecase.DeleteWorkoutPresetUseCase
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.GetSelectedWorkoutPresetUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetWorkoutPresetsUseCase
import com.app.training.domain.usecase.SaveCustomExerciseUseCase
import com.app.training.domain.usecase.SaveSettingsUseCase
import com.app.training.domain.usecase.SaveUserNameUseCase
import com.app.training.domain.usecase.SaveWorkoutPresetUseCase
import com.app.training.domain.usecase.SelectWorkoutPresetUseCase
import com.app.training.domain.usecase.ToggleExerciseUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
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
    private val updateReminderSettingsUseCase: UpdateReminderSettingsUseCase,
    getUserProfileUseCase: GetUserProfileUseCase,
    private val saveUserNameUseCase: SaveUserNameUseCase,
    getWorkoutPresetsUseCase: GetWorkoutPresetsUseCase,
    getSelectedWorkoutPresetUseCase: GetSelectedWorkoutPresetUseCase,
    private val selectWorkoutPresetUseCase: SelectWorkoutPresetUseCase,
    private val saveWorkoutPresetUseCase: SaveWorkoutPresetUseCase,
    private val deleteWorkoutPresetUseCase: DeleteWorkoutPresetUseCase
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

    val userNameState: StateFlow<String> = getUserProfileUseCase()
        .map { it.name }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )

    val presetsState: StateFlow<List<WorkoutPreset>> = getWorkoutPresetsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = WorkoutPreset.DEFAULT_PRESETS
        )

    val selectedPresetIdState: StateFlow<String> = getSelectedWorkoutPresetUseCase()
        .map { it.id }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = WorkoutPreset.ID_FULL_WORKOUT
        )

    init {
        viewModelScope.launch {
            getSettingsUseCase().collectLatest { settings ->
                _settingsState.value = settings
            }
        }
    }

    fun updateUserName(newName: String) {
        if (newName.isBlank()) return
        viewModelScope.launch {
            saveUserNameUseCase(newName.trim())
        }
    }

    fun selectPreset(presetId: String) {
        viewModelScope.launch {
            selectWorkoutPresetUseCase(presetId)
        }
    }

    fun addWorkoutPreset(
        name: String,
        exerciseNames: List<String>,
        workIntervalSec: Int,
        totalSets: Int,
        levelLabel: String
    ) {
        if (name.isBlank()) return
        viewModelScope.launch {
            saveWorkoutPresetUseCase(
                WorkoutPreset(
                    id = "custom_${System.currentTimeMillis()}",
                    name = name.trim(),
                    exerciseNames = exerciseNames,
                    workIntervalSec = workIntervalSec.coerceIn(10, 300),
                    restIntervalSec = _settingsState.value.restIntervalSec,
                    totalSets = totalSets.coerceIn(1, 50),
                    levelLabel = levelLabel,
                    isDefault = false
                )
            )
        }
    }

    fun deleteWorkoutPreset(presetId: String) {
        viewModelScope.launch {
            deleteWorkoutPresetUseCase(presetId)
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
