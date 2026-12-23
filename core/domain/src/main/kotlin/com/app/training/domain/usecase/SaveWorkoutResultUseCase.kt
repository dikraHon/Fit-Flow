package com.app.training.domain.usecase

import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.repository.ExerciseRepository
import com.app.training.domain.repository.ProgressRepository
import com.app.training.domain.repository.WorkoutRepository

class SaveWorkoutResultUseCase(
    private val workoutRepository: WorkoutRepository,
    private val progressRepository: ProgressRepository,
    private val exerciseRepository: ExerciseRepository,
    private val calculateXpUseCase: CalculateXpUseCase,
    private val timeProvider: TimeProvider
) {
    suspend operator fun invoke(rawResult: WorkoutResult): WorkoutResult {
        val timestampedResult = if (rawResult.dateMillis == 0L) {
            rawResult.copy(dateMillis = timeProvider.currentTimeMillis())
        } else {
            rawResult
        }
        val earnedXp = calculateXpUseCase(timestampedResult)
        val finalResult = timestampedResult.copy(xpEarned = earnedXp)
        val insertedId = workoutRepository.saveWorkoutResult(finalResult)
        progressRepository.addXp(earnedXp)

        if (!timestampedResult.hasFailedExercises) {
            exerciseRepository.incrementEnabledExercisesDifficulty()
        }

        return finalResult.copy(id = insertedId)
    }
}
