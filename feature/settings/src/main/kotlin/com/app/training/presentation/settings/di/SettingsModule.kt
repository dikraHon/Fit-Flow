package com.app.training.presentation.settings.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.settings.SettingsScreen
import com.app.training.presentation.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val settingsModule = module {
    viewModel {
        SettingsViewModel(
            getSettingsUseCase = get(),
            saveSettingsUseCase = get(),
            getExercisesUseCase = get(),
            saveCustomExerciseUseCase = get(),
            toggleExerciseUseCase = get(),
            deleteCustomExerciseUseCase = get(),
            getReminderSettingsUseCase = get(),
            updateReminderSettingsUseCase = get(),
            getUserProfileUseCase = get(),
            saveUserNameUseCase = get(),
            getWorkoutPresetsUseCase = get(),
            getSelectedWorkoutPresetUseCase = get(),
            selectWorkoutPresetUseCase = get(),
            saveWorkoutPresetUseCase = get(),
            deleteWorkoutPresetUseCase = get()
        )
    }
    single<NavEntryContributor>(named("settings")) {
        val drawerController = get<AppDrawerController>()
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.Settings> {
                SettingsScreen(
                    onOpenMenu = { drawerController.open() },
                    onNavigateBack = { navigator.navigateBack() }
                )
            }
        }
    }
}
