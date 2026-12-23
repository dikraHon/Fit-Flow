package com.app.training.data.repository

import com.app.training.data.local.datastore.ReminderDataStore
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.repository.ReminderRepository
import kotlinx.coroutines.flow.Flow

class ReminderRepositoryImpl(
    private val reminderDataStore: ReminderDataStore
) : ReminderRepository {

    override fun getReminderSettings(): Flow<ReminderSettings> =
        reminderDataStore.reminderSettingsFlow

    override suspend fun saveReminderSettings(settings: ReminderSettings) {
        reminderDataStore.saveReminderSettings(settings)
    }
}
