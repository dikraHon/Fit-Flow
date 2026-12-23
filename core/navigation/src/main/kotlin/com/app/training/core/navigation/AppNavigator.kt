package com.app.training.core.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

interface AppNavigator {
    val backStack: SnapshotStateList<ScreenNavKey>
    val currentKey: ScreenNavKey
        get() = backStack.lastOrNull() ?: ScreenNavKey.Onboarding

    fun navigate(key: ScreenNavKey)
    fun replaceAll(key: ScreenNavKey)
    fun navigateBack()
    fun returnToRoot()
}

class BackStackAppNavigator(
    startDestination: ScreenNavKey = ScreenNavKey.Onboarding
) : AppNavigator {
    override val backStack: SnapshotStateList<ScreenNavKey> = mutableStateListOf(startDestination)

    override fun navigate(key: ScreenNavKey) {
        if (backStack.lastOrNull() != key) {
            backStack.add(key)
        }
    }

    override fun replaceAll(key: ScreenNavKey) {
        backStack.clear()
        backStack.add(key)
    }

    override fun navigateBack() {
        if (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }

    override fun returnToRoot() {
        while (backStack.size > 1) {
            backStack.removeAt(backStack.lastIndex)
        }
    }
}
