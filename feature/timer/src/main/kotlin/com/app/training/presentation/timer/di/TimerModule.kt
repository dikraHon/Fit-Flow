package com.app.training.presentation.timer.di

import com.app.training.core.navigation.AppDrawerController
import com.app.training.core.navigation.NavEntryContributor
import com.app.training.core.navigation.ScreenNavKey
import com.app.training.domain.model.WorkoutResult
import com.app.training.presentation.timer.TimerScreen
import com.app.training.presentation.timer.TimerViewModel
import com.app.training.presentation.timer.WorkoutResultScreen
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val timerModule = module {
    viewModel { (isContinue: Boolean) ->
        TimerViewModel(
            isContinue = isContinue,
            getSettingsUseCase = get(),
            getExercisesUseCase = get(),
            getSelectedWorkoutPresetUseCase = get(),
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
                    onWorkoutFinished = { result ->
                        navigator.replaceAll(ScreenNavKey.MainMenu)
                        navigator.navigate(
                            ScreenNavKey.WorkoutResult(
                                durationSeconds = result.durationSeconds,
                                totalSets = result.totalSets,
                                completedSets = result.completedSets,
                                totalPushUps = result.totalPushUps,
                                totalCrunches = result.totalCrunches,
                                totalPlankSeconds = result.totalPlankSeconds,
                                bonusSeconds = result.bonusSeconds,
                                xpEarned = result.xpEarned,
                                hasFailedExercises = result.hasFailedExercises
                            )
                        )
                    }
                )
            }
            entry<ScreenNavKey.WorkoutResult> { key ->
                WorkoutResultScreen(
                    result = WorkoutResult(
                        durationSeconds = key.durationSeconds,
                        totalSets = key.totalSets,
                        completedSets = key.completedSets,
                        totalPushUps = key.totalPushUps,
                        totalCrunches = key.totalCrunches,
                        totalPlankSeconds = key.totalPlankSeconds,
                        bonusSeconds = key.bonusSeconds,
                        xpEarned = key.xpEarned,
                        hasFailedExercises = key.hasFailedExercises
                    ),
                    onDone = { navigator.returnToRoot() }
                )
            }
        }
    }
}
