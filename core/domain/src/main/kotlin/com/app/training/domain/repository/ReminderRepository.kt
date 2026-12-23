package com.app.training.domain.repository

import com.app.training.domain.model.ReminderSettings
import kotlinx.coroutines.flow.Flow

interface ReminderRepository {
    fun getReminderSettings(): Flow<ReminderSettings>
    suspend fun saveReminderSettings(settings: ReminderSettings)
}
