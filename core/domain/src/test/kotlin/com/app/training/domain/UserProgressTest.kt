package com.app.training.domain

import com.app.training.domain.model.UserProgress
import org.junit.Assert.assertEquals
import org.junit.Test

class UserProgressTest {

    @Test
    fun testLevelThresholds() {
        assertEquals(1, UserProgress.calculateLevel(0))
        assertEquals(1, UserProgress.calculateLevel(999))
        assertEquals(2, UserProgress.calculateLevel(1000))
        assertEquals(2, UserProgress.calculateLevel(2499))
        assertEquals(3, UserProgress.calculateLevel(2500))
        assertEquals(4, UserProgress.calculateLevel(5000))
        assertEquals(5, UserProgress.calculateLevel(9000))
    }

    @Test
    fun testProgressPercentage() {
        val progressZero = UserProgress(totalXp = 0)
        assertEquals(0.0f, progressZero.progressPercentage, 0.01f)

        val progressHalfLevelOne = UserProgress(totalXp = 500)
        assertEquals(0.5f, progressHalfLevelOne.progressPercentage, 0.01f)

        // Level 2 threshold is 1000..2500 (span = 1500). At 1750 XP, span progress is 750 / 1500 = 0.5
        val progressHalfLevelTwo = UserProgress(totalXp = 1750)
        assertEquals(0.5f, progressHalfLevelTwo.progressPercentage, 0.01f)
    }
}
