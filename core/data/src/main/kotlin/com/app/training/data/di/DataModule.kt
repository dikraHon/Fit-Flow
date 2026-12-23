package com.app.training.data.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import com.app.training.data.local.datastore.DataStoreConfig
import com.app.training.data.local.datastore.ReminderDataStore
import com.app.training.data.local.datastore.SettingsDataStore
import com.app.training.data.local.datastore.UserProfileDataStore
import com.app.training.data.local.datastore.WorkoutPresetDataStore
import com.app.training.data.local.db.DatabaseConfig
import com.app.training.data.local.db.FitFlowDatabase
import com.app.training.data.reminder.AlarmWorkoutReminderScheduler
import com.app.training.data.reminder.WorkoutReminderNotifier
import com.app.training.data.repository.ExerciseRepositoryImpl
import com.app.training.data.repository.ProgressRepositoryImpl
import com.app.training.data.repository.ReminderRepositoryImpl
import com.app.training.data.repository.SettingsRepositoryImpl
import com.app.training.data.repository.UserProfileRepositoryImpl
import com.app.training.data.repository.WorkoutPresetRepositoryImpl
import com.app.training.data.repository.WorkoutRepositoryImpl
import com.app.training.data.sound.SoundVibratorManagerImpl
import com.app.training.domain.reminder.WorkoutReminderScheduler
import com.app.training.domain.repository.ExerciseRepository
import com.app.training.domain.repository.ProgressRepository
import com.app.training.domain.repository.ReminderRepository
import com.app.training.domain.repository.SettingsRepository
import com.app.training.domain.repository.UserProfileRepository
import com.app.training.domain.repository.WorkoutPresetRepository
import com.app.training.domain.repository.WorkoutRepository
import com.app.training.domain.sound.SoundVibratorManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single {
        val config = get<DatabaseConfig>()
        Room.databaseBuilder(
            androidContext(),
            FitFlowDatabase::class.java,
            config.name
        ).fallbackToDestructiveMigration(true).build()
    }
    single { get<FitFlowDatabase>().workoutResultDao() }
    single { get<FitFlowDatabase>().userProgressDao() }
    single { get<FitFlowDatabase>().customExerciseDao() }

    single<DataStore<Preferences>> {
        val config = get<DataStoreConfig>()
        SettingsDataStore.createDataStore(androidContext(), config)
    }
    single { SettingsDataStore(get()) }
    single { UserProfileDataStore(get()) }
    single { ReminderDataStore(get()) }
    single { WorkoutPresetDataStore(get()) }

    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
    single<UserProfileRepository> { UserProfileRepositoryImpl(get()) }
    single<ReminderRepository> { ReminderRepositoryImpl(get()) }
    single<WorkoutPresetRepository> { WorkoutPresetRepositoryImpl(get()) }
    single<WorkoutRepository> { WorkoutRepositoryImpl(get()) }
    single<ProgressRepository> { ProgressRepositoryImpl(get()) }
    single<ExerciseRepository> { ExerciseRepositoryImpl(get()) }

    single { WorkoutReminderNotifier(androidContext(), get()) }
    single<WorkoutReminderScheduler> { AlarmWorkoutReminderScheduler(androidContext(), get()) }

    factory<SoundVibratorManager> { SoundVibratorManagerImpl(androidContext()) }
}
