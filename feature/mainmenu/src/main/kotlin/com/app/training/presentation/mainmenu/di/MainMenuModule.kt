package com.app.training.presentation.mainmenu.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.mainmenu.MainMenuScreen
import com.app.training.presentation.mainmenu.MainMenuViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val mainMenuModule = module {
    viewModel {
        MainMenuViewModel(
            getUserProfileUseCase = get(),
            getUserProgressUseCase = get(),
            getTodayWorkoutsUseCase = get(),
            getExercisesUseCase = get(),
            getSettingsUseCase = get(),
            getReminderSettingsUseCase = get(),
            updateReminderSettingsUseCase = get(),
            getWorkoutPresetsUseCase = get(),
            getSelectedWorkoutPresetUseCase = get(),
            selectWorkoutPresetUseCase = get()
        )
    }
    single<NavEntryContributor>(named("mainMenu")) {
        val drawerController = get<AppDrawerController>()
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.MainMenu> {
                MainMenuScreen(
                    onOpenMenu = { drawerController.open() },
                    onNavigateToTimer = { isContinue ->
                        navigator.navigate(ScreenNavKey.Timer(isContinue = isContinue))
                    },
                    onNavigateToSettings = {
                        navigator.navigate(ScreenNavKey.Settings)
                    },
                    onNavigateToStatistics = {
                        navigator.navigate(ScreenNavKey.Statistics)
                    }
                )
            }
        }
    }
}
