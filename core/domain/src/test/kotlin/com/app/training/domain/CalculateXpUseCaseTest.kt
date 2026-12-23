package com.app.training.domain

import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.usecase.CalculateXpUseCase
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculateXpUseCaseTest {

    private val calculateXpUseCase = CalculateXpUseCase()

    @Test
    fun testFullWorkoutXpCalculation() {
        val workoutResult = WorkoutResult(
            durationSeconds = 1800,
            totalSets = 15,
            completedSets = 15,
            totalPushUps = 75,
            totalCrunches = 75,
            totalPlankSeconds = 300,
            bonusSeconds = 120
        )

        val xp = calculateXpUseCase(workoutResult)

        assertEquals(229, xp)
    }

    @Test
    fun testPartialWorkoutXpCalculation() {
        val workoutResult = WorkoutResult(
            durationSeconds = 600,
            totalSets = 15,
            completedSets = 5,
            totalPushUps = 30,
            totalCrunches = 30,
            totalPlankSeconds = 60,
            bonusSeconds = 0
        )

        val xp = calculateXpUseCase(workoutResult)

        assertEquals(63, xp)
    }
}
