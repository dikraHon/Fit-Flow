package com.app.training.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ReminderDataStore(
    private val dataStore: DataStore<Preferences>
) {
    private object PreferenceKeys {
        val REMINDER_FREQUENCY = stringPreferencesKey("reminder_frequency")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
    }

    val reminderSettingsFlow: Flow<ReminderSettings> = dataStore.data.map { preferences ->
        val rawFrequency = preferences[PreferenceKeys.REMINDER_FREQUENCY]
        val frequency = rawFrequency?.let {
            runCatching { ReminderFrequency.valueOf(it) }.getOrNull()
        } ?: ReminderFrequency.OFF

        ReminderSettings(
            frequency = frequency,
            hour = (preferences[PreferenceKeys.REMINDER_HOUR] ?: 19).coerceIn(0, 23),
            minute = (preferences[PreferenceKeys.REMINDER_MINUTE] ?: 0).coerceIn(0, 59)
        )
    }

    suspend fun saveReminderSettings(settings: ReminderSettings) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.REMINDER_FREQUENCY] = settings.frequency.name
            preferences[PreferenceKeys.REMINDER_HOUR] = settings.hour.coerceIn(0, 23)
            preferences[PreferenceKeys.REMINDER_MINUTE] = settings.minute.coerceIn(0, 59)
        }
    }
}
