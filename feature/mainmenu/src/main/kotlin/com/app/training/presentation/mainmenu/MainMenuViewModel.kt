package com.app.training.presentation.mainmenu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.model.UserProgress
import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.GetSelectedWorkoutPresetUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetUserProgressUseCase
import com.app.training.domain.usecase.GetWorkoutPresetsUseCase
import com.app.training.domain.usecase.SelectWorkoutPresetUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class WorkoutCardUiModel(
    val id: String,
    val title: String,
    val subtitle: String,
    val durationText: String,
    val levelText: String
)

data class MainMenuUiState(
    val userName: String = "",
    val userProgress: UserProgress = UserProgress(totalXp = 0, level = 1),
    val hasTrainedToday: Boolean = false,
    val completedSetsToday: Int = 0,
    val workoutCards: List<WorkoutCardUiModel> = emptyList(),
    val selectedCardId: String = WorkoutPreset.ID_FULL_WORKOUT,
    val reminderSettings: ReminderSettings = ReminderSettings()
)

class MainMenuViewModel(
    getUserProfileUseCase: GetUserProfileUseCase,
    getUserProgressUseCase: GetUserProgressUseCase,
    getTodayWorkoutsUseCase: GetTodayWorkoutsUseCase,
    getExercisesUseCase: GetExercisesUseCase,
    getSettingsUseCase: GetSettingsUseCase,
    getReminderSettingsUseCase: GetReminderSettingsUseCase,
    private val updateReminderSettingsUseCase: UpdateReminderSettingsUseCase,
    getWorkoutPresetsUseCase: GetWorkoutPresetsUseCase,
    getSelectedWorkoutPresetUseCase: GetSelectedWorkoutPresetUseCase,
    private val selectWorkoutPresetUseCase: SelectWorkoutPresetUseCase
) : ViewModel() {

    private val profileAndWorkoutFlow = combine(
        getUserProfileUseCase(),
        getUserProgressUseCase(),
        getTodayWorkoutsUseCase(),
        getExercisesUseCase.getEnabled(),
        getSettingsUseCase()
    ) { profile, progress, todayWorkouts, enabledExercises, settings ->
        ProfileWorkoutSnapshot(
            userName = profile.name,
            userProgress = progress,
            hasTrainedToday = todayWorkouts.isNotEmpty(),
            completedSetsToday = todayWorkouts.sumOf { it.completedSets },
            enabledExercises = enabledExercises.ifEmpty { CustomExercise.DEFAULT_EXERCISES },
            settings = settings
        )
    }

    val uiState: StateFlow<MainMenuUiState> = combine(
        profileAndWorkoutFlow,
        getWorkoutPresetsUseCase(),
        getSelectedWorkoutPresetUseCase(),
        getReminderSettingsUseCase()
    ) { snapshot, presets, selectedPreset, reminders ->
        MainMenuUiState(
            userName = snapshot.userName,
            userProgress = snapshot.userProgress,
            hasTrainedToday = snapshot.hasTrainedToday,
            completedSetsToday = snapshot.completedSetsToday,
            workoutCards = presets.map { preset ->
                toCardUiModel(preset, snapshot.enabledExercises, snapshot.settings)
            },
            selectedCardId = selectedPreset.id,
            reminderSettings = reminders
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainMenuUiState()
    )

    fun selectWorkoutCard(cardId: String) {
        viewModelScope.launch {
            selectWorkoutPresetUseCase(cardId)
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

    private fun toCardUiModel(
        preset: WorkoutPreset,
        enabledExercises: List<CustomExercise>,
        settings: WorkoutSettings
    ): WorkoutCardUiModel {
        val subtitle = if (preset.usesAllEnabledExercises) {
            enabledExercises.take(3).joinToString(", ") { it.name }
        } else {
            preset.exerciseNames.take(3).joinToString(", ")
        }
        val durationSec = if (preset.usesAllEnabledExercises) {
            settings.workIntervalSec
        } else {
            preset.workIntervalSec
        }
        val levelLabel = if (preset.usesAllEnabledExercises) {
            when {
                settings.totalSets <= 9 -> "Начальный"
                settings.totalSets <= 18 -> "Средний уровень"
                else -> "Pro уровень"
            }
        } else {
            preset.levelLabel
        }

        return WorkoutCardUiModel(
            id = preset.id,
            title = preset.name,
            subtitle = subtitle,
            durationText = "$durationSec сек",
            levelText = levelLabel
        )
    }

    private data class ProfileWorkoutSnapshot(
        val userName: String,
        val userProgress: UserProgress,
        val hasTrainedToday: Boolean,
        val completedSetsToday: Int,
        val enabledExercises: List<CustomExercise>,
        val settings: WorkoutSettings
    )
}
