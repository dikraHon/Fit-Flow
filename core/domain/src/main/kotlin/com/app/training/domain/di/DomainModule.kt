package com.app.training.domain.di

import com.app.training.domain.usecase.CalculateXpUseCase
import com.app.training.domain.usecase.DeleteCustomExerciseUseCase
import com.app.training.domain.usecase.DeleteWorkoutPresetUseCase
import com.app.training.domain.usecase.GetExercisesUseCase
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.GetSelectedWorkoutPresetUseCase
import com.app.training.domain.usecase.GetSettingsUseCase
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetUserProgressUseCase
import com.app.training.domain.usecase.GetWorkoutHistoryUseCase
import com.app.training.domain.usecase.GetWorkoutPresetsUseCase
import com.app.training.domain.usecase.ResetAllProgressUseCase
import com.app.training.domain.usecase.SaveCustomExerciseUseCase
import com.app.training.domain.usecase.SaveSettingsUseCase
import com.app.training.domain.usecase.SaveUserNameUseCase
import com.app.training.domain.usecase.SaveWorkoutPresetUseCase
import com.app.training.domain.usecase.SaveWorkoutResultUseCase
import com.app.training.domain.usecase.SelectWorkoutPresetUseCase
import com.app.training.domain.usecase.ToggleExerciseUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { CalculateXpUseCase() }
    factory { GetSettingsUseCase(get()) }
    factory { SaveSettingsUseCase(get()) }
    factory { GetWorkoutHistoryUseCase(get()) }
    factory { GetTodayWorkoutsUseCase(get(), get()) }
    factory { SaveWorkoutResultUseCase(get(), get(), get(), get(), get()) }
    factory { GetUserProfileUseCase(get()) }
    factory { SaveUserNameUseCase(get()) }
    factory { GetUserProgressUseCase(get()) }
    factory { GetReminderSettingsUseCase(get()) }
    factory { UpdateReminderSettingsUseCase(get(), get()) }
    factory { ResetAllProgressUseCase(get(), get()) }
    factory { GetExercisesUseCase(get()) }
    factory { SaveCustomExerciseUseCase(get()) }
    factory { ToggleExerciseUseCase(get()) }
    factory { DeleteCustomExerciseUseCase(get()) }
    factory { GetWorkoutPresetsUseCase(get()) }
    factory { GetSelectedWorkoutPresetUseCase(get()) }
    factory { SelectWorkoutPresetUseCase(get()) }
    factory { SaveWorkoutPresetUseCase(get()) }
    factory { DeleteWorkoutPresetUseCase(get()) }
}
