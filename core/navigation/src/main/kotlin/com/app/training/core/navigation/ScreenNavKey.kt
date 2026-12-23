package com.app.training.core.navigation

import androidx.navigation3.runtime.NavKey

sealed interface ScreenNavKey : NavKey {
    data object Onboarding : ScreenNavKey
    data object MainMenu : ScreenNavKey
    data class Timer(
        val isContinue: Boolean = false,
        val sessionId: Long = System.nanoTime()
    ) : ScreenNavKey
    data object Settings : ScreenNavKey
    data object Statistics : ScreenNavKey
}
