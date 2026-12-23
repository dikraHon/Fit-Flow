package com.app.training.core.navigation

import androidx.navigation3.runtime.NavKey

sealed interface ScreenNavKey : NavKey {
    data object Onboarding : ScreenNavKey
    data object MainMenu : ScreenNavKey
    data class Timer(
        val isContinue: Boolean = false,
        val sessionId: Long = System.nanoTime()
    ) : ScreenNavKey
    data class WorkoutResult(
        val durationSeconds: Int,
        val totalSets: Int,
        val completedSets: Int,
        val totalPushUps: Int,
        val totalCrunches: Int,
        val totalPlankSeconds: Int,
        val bonusSeconds: Int,
        val xpEarned: Int,
        val hasFailedExercises: Boolean
    ) : ScreenNavKey
    data object Settings : ScreenNavKey
    data object Statistics : ScreenNavKey
}
