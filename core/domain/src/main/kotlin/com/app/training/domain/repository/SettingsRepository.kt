package com.app.training.domain.repository

import com.app.training.domain.model.WorkoutSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getSettings(): Flow<WorkoutSettings>
    suspend fun saveSettings(settings: WorkoutSettings)
}
