package com.app.training.core.navigation

import androidx.navigation3.runtime.EntryProviderScope

fun interface NavEntryContributor {
    fun EntryProviderScope<ScreenNavKey>.register(navigator: AppNavigator)
}
