package com.app.training.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStoreFile
import com.app.training.domain.model.WorkoutSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

data class DataStoreConfig(
    val name: String = "fitflow_settings"
)

class SettingsDataStore(
    private val dataStore: DataStore<Preferences>
) {
    private object PreferenceKeys {
        val PUSH_UPS_COUNT = intPreferencesKey("push_ups_count")
        val CRUNCHES_COUNT = intPreferencesKey("crunches_count")
        val PLANK_DURATION_SEC = intPreferencesKey("plank_duration_sec")
        val WORK_INTERVAL_SEC = intPreferencesKey("work_interval_sec")
        val REST_INTERVAL_SEC = intPreferencesKey("rest_interval_sec")
        val TOTAL_SETS = intPreferencesKey("total_sets")
    }

    val settingsFlow: Flow<WorkoutSettings> = dataStore.data.map { preferences ->
        WorkoutSettings(
            pushUpsCount = preferences[PreferenceKeys.PUSH_UPS_COUNT] ?: 15,
            crunchesCount = preferences[PreferenceKeys.CRUNCHES_COUNT] ?: 15,
            plankDurationSec = preferences[PreferenceKeys.PLANK_DURATION_SEC] ?: 60,
            workIntervalSec = preferences[PreferenceKeys.WORK_INTERVAL_SEC] ?: 60,
            restIntervalSec = preferences[PreferenceKeys.REST_INTERVAL_SEC] ?: 60,
            totalSets = preferences[PreferenceKeys.TOTAL_SETS] ?: 15
        )
    }

    suspend fun saveSettings(settings: WorkoutSettings) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.PUSH_UPS_COUNT] = settings.pushUpsCount
            preferences[PreferenceKeys.CRUNCHES_COUNT] = settings.crunchesCount
            preferences[PreferenceKeys.PLANK_DURATION_SEC] = settings.plankDurationSec
            preferences[PreferenceKeys.WORK_INTERVAL_SEC] = settings.workIntervalSec
            preferences[PreferenceKeys.REST_INTERVAL_SEC] = settings.restIntervalSec
            preferences[PreferenceKeys.TOTAL_SETS] = settings.totalSets
        }
    }

    companion object {
        fun createDataStore(context: Context, config: DataStoreConfig): DataStore<Preferences> =
            PreferenceDataStoreFactory.create {
                context.preferencesDataStoreFile(config.name)
            }
    }
}
