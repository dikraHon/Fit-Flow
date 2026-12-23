package com.app.training.presentation.settings.di

import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.settings.SettingsScreen
import com.app.training.presentation.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val settingsModule = module {
    viewModel { SettingsViewModel(get(), get(), get(), get(), get(), get()) }
    single<NavEntryContributor>(named("settings")) {
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.Settings> {
                SettingsScreen(
                    onNavigateBack = { navigator.navigateBack() }
                )
            }
        }
    }
}
