package com.app.training.presentation.mainmenu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.model.UserProgress
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetUserProgressUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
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
    val selectedCardId: String = "full_workout",
    val reminderSettings: ReminderSettings = ReminderSettings()
)

class MainMenuViewModel(
    getUserProfileUseCase: GetUserProfileUseCase,
    getUserProgressUseCase: GetUserProgressUseCase,
    getTodayWorkoutsUseCase: GetTodayWorkoutsUseCase,
    getExercisesUseCase: GetExercisesUseCase,
    getSettingsUseCase: GetSettingsUseCase,
    getReminderSettingsUseCase: GetReminderSettingsUseCase,
    private val updateReminderSettingsUseCase: UpdateReminderSettingsUseCase
) : ViewModel() {

    private val selectedCardId = MutableStateFlow("full_workout")

    private val coreFlow = combine(
        getUserProfileUseCase(),
        getUserProgressUseCase(),
        getTodayWorkoutsUseCase(),
        getExercisesUseCase.getEnabled(),
        getSettingsUseCase()
    ) { profile, progress, todayWorkouts, enabledExercises, settings ->
        val exercises = if (enabledExercises.isNotEmpty()) {
            enabledExercises
        } else {
            CustomExercise.DEFAULT_EXERCISES
        }
        MainMenuUiState(
            userName = profile.name,
            userProgress = progress,
            hasTrainedToday = todayWorkouts.isNotEmpty(),
            completedSetsToday = todayWorkouts.sumOf { it.completedSets },
            workoutCards = buildWorkoutCards(exercises, settings)
        )
    }

    val uiState: StateFlow<MainMenuUiState> = combine(
        coreFlow,
        selectedCardId,
        getReminderSettingsUseCase()
    ) { state, selectedId, reminders ->
        state.copy(
            selectedCardId = selectedId,
            reminderSettings = reminders
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainMenuUiState()
    )

    fun selectWorkoutCard(cardId: String) {
        selectedCardId.value = cardId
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

    private fun buildWorkoutCards(
        exercises: List<CustomExercise>,
        settings: WorkoutSettings
    ): List<WorkoutCardUiModel> {
        val levelLabel = when {
            settings.totalSets <= 9 -> "Начальный"
            settings.totalSets <= 18 -> "Средний уровень"
            else -> "Pro уровень"
        }

        val allSubtitle = exercises.take(3).joinToString(", ") { it.name }
        val repExercises = exercises.filter { !it.isTimeBased }
        val strengthSubtitle = if (repExercises.isNotEmpty()) {
            repExercises.take(2).joinToString(", ") { it.name }
        } else {
            exercises.take(2).joinToString(", ") { it.name }
        }

        val focusExercise = exercises.firstOrNull { it.isTimeBased } ?: exercises.last()
        val focusDuration = if (focusExercise.isTimeBased) {
            "${focusExercise.targetValue} сек"
        } else {
            "${settings.workIntervalSec} сек"
        }

        return listOf(
            WorkoutCardUiModel(
                id = "full_workout",
                title = "Тренировка",
                subtitle = allSubtitle,
                durationText = "${settings.workIntervalSec} сек",
                levelText = levelLabel
            ),
            WorkoutCardUiModel(
                id = "basic_strength",
                title = "Базовая силовая",
                subtitle = strengthSubtitle,
                durationText = "${settings.workIntervalSec} сек",
                levelText = levelLabel
            ),
            WorkoutCardUiModel(
                id = "focus_exercise",
                title = focusExercise.name,
                subtitle = focusExercise.targetText,
                durationText = focusDuration,
                levelText = levelLabel
            )
        )
    }
}
