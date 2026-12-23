package com.app.training.presentation.timer.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.presentation.timer.TimerScreen
import com.app.training.presentation.timer.TimerViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val timerModule = module {
    viewModel { (isContinue: Boolean) ->
        TimerViewModel(
            isContinue = isContinue,
            getSettingsUseCase = get(),
            getExercisesUseCase = get(),
            saveWorkoutResultUseCase = get(),
            getTodayWorkoutsUseCase = get(),
            soundVibratorManager = get(),
            timeProvider = get()
        )
    }
    single<NavEntryContributor>(named("timer")) {
        val drawerController = get<AppDrawerController>()
        NavEntryContributor { navigator ->
            entry<ScreenNavKey.Timer> { key ->
                TimerScreen(
                    isContinue = key.isContinue,
                    onOpenMenu = { drawerController.open() },
                    onNavigateToMenu = { navigator.returnToRoot() }
                )
            }
        }
    }
}
