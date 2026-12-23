package com.app.training.data.repository

import com.app.training.data.local.datastore.SettingsDataStore
import com.app.training.domain.model.WorkoutSettings
import com.app.training.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val settingsDataStore: SettingsDataStore
) : SettingsRepository {

    override fun getSettings(): Flow<WorkoutSettings> = settingsDataStore.settingsFlow

    override suspend fun saveSettings(settings: WorkoutSettings) {
        settingsDataStore.saveSettings(settings)
    }
}
