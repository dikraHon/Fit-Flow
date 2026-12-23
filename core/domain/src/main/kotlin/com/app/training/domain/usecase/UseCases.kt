package com.app.training.domain.usecase

import com.app.training.domain.model.CustomExercise
import com.app.training.domain.model.UserProgress
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.repository.ExerciseRepository
import com.app.training.domain.repository.ProgressRepository
import com.app.training.domain.repository.SettingsRepository
import com.app.training.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow

class GetSettingsUseCase(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(): Flow<WorkoutSettings> = settingsRepository.getSettings()
}

class SaveSettingsUseCase(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(settings: WorkoutSettings) {
        settingsRepository.saveSettings(settings)
    }
}

class GetExercisesUseCase(
    private val exerciseRepository: ExerciseRepository
) {
    fun getAll(): Flow<List<CustomExercise>> = exerciseRepository.getAllExercises()
    fun getEnabled(): Flow<List<CustomExercise>> = exerciseRepository.getEnabledExercises()
}

class SaveCustomExerciseUseCase(
    private val exerciseRepository: ExerciseRepository
) {
    suspend operator fun invoke(exercise: CustomExercise): Long =
        exerciseRepository.saveExercise(exercise)

    suspend fun updateTarget(id: Long, newTarget: Int) {
        exerciseRepository.updateTargetValue(id, newTarget)
    }
}

class ToggleExerciseUseCase(
    private val exerciseRepository: ExerciseRepository
) {
    suspend operator fun invoke(id: Long, isEnabled: Boolean) {
        exerciseRepository.toggleExerciseEnabled(id, isEnabled)
    }
}

class DeleteCustomExerciseUseCase(
    private val exerciseRepository: ExerciseRepository
) {
    suspend operator fun invoke(id: Long) {
        exerciseRepository.deleteExercise(id)
    }
}

class GetUserProgressUseCase(
    private val progressRepository: ProgressRepository
) {
    operator fun invoke(): Flow<UserProgress> = progressRepository.getUserProgress()
}

class GetWorkoutHistoryUseCase(
    private val workoutRepository: WorkoutRepository
) {
    operator fun invoke(): Flow<List<WorkoutResult>> = workoutRepository.getAllWorkouts()
}

class ResetAllProgressUseCase(
    private val workoutRepository: WorkoutRepository,
    private val progressRepository: ProgressRepository
) {
    suspend operator fun invoke() {
        workoutRepository.clearAllWorkouts()
        progressRepository.resetProgress()
    }
}
