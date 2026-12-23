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
            durationSeconds = 1800, // 1800 / 15 = 120 XP
            totalSets = 15,
            completedSets = 15,     // Completion bonus -> 30 XP
            totalPushUps = 75,      // 75 * 0.34 = 25 XP
            totalCrunches = 75,     // 75 * 0.25 = 18 XP
            totalPlankSeconds = 300, // 300 * 0.1 = 30 XP
            bonusSeconds = 120      // 120 / 20 = 6 XP
        )

        val xp = calculateXpUseCase(workoutResult)

        // Expected: 120 + 25 + 18 + 30 + 6 + 30 = 229 XP
        assertEquals(229, xp)
    }

    @Test
    fun testPartialWorkoutXpCalculation() {
        val workoutResult = WorkoutResult(
            durationSeconds = 600, // 40 XP
            totalSets = 15,
            completedSets = 5,
            totalPushUps = 30,     // 10 XP
            totalCrunches = 30,    // 7 XP
            totalPlankSeconds = 60,// 6 XP
            bonusSeconds = 0
        )

        val xp = calculateXpUseCase(workoutResult)

        // Expected: 40 + 10 + 7 + 6 = 63 XP
        assertEquals(63, xp)
    }
}
