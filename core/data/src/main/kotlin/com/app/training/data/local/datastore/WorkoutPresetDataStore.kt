package com.app.training.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.app.training.domain.model.WorkoutPreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

class WorkoutPresetDataStore(
    private val dataStore: DataStore<Preferences>
) {
    private object PreferenceKeys {
        val CUSTOM_PRESETS_JSON = stringPreferencesKey("custom_workout_presets_json")
        val SELECTED_PRESET_ID = stringPreferencesKey("selected_workout_preset_id")
    }

    val allPresetsFlow: Flow<List<WorkoutPreset>> = dataStore.data.map { preferences ->
        val customPresets = parsePresets(preferences[PreferenceKeys.CUSTOM_PRESETS_JSON])
        WorkoutPreset.DEFAULT_PRESETS + customPresets
    }

    val selectedPresetIdFlow: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferenceKeys.SELECTED_PRESET_ID] ?: WorkoutPreset.ID_FULL_WORKOUT
    }

    suspend fun selectPreset(id: String) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.SELECTED_PRESET_ID] = id
        }
    }

    suspend fun saveCustomPreset(preset: WorkoutPreset) {
        dataStore.edit { preferences ->
            val current = parsePresets(preferences[PreferenceKeys.CUSTOM_PRESETS_JSON]).toMutableList()
            val normalized = preset.copy(isDefault = false)
            val existingIndex = current.indexOfFirst { it.id == normalized.id }
            if (existingIndex >= 0) {
                current[existingIndex] = normalized
            } else {
                current.add(normalized)
            }
            preferences[PreferenceKeys.CUSTOM_PRESETS_JSON] = serializePresets(current)
            preferences[PreferenceKeys.SELECTED_PRESET_ID] = normalized.id
        }
    }

    suspend fun deleteCustomPreset(id: String) {
        dataStore.edit { preferences ->
            val current = parsePresets(preferences[PreferenceKeys.CUSTOM_PRESETS_JSON])
                .filterNot { it.id == id }
            preferences[PreferenceKeys.CUSTOM_PRESETS_JSON] = serializePresets(current)
            if (preferences[PreferenceKeys.SELECTED_PRESET_ID] == id) {
                preferences[PreferenceKeys.SELECTED_PRESET_ID] = WorkoutPreset.ID_FULL_WORKOUT
            }
        }
    }

    private fun parsePresets(raw: String?): List<WorkoutPreset> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val exArray = obj.optJSONArray("exerciseNames")
                    val exercises = buildList {
                        if (exArray != null) {
                            for (j in 0 until exArray.length()) {
                                add(exArray.getString(j))
                            }
                        }
                    }
                    add(
                        WorkoutPreset(
                            id = obj.getString("id"),
                            name = obj.getString("name"),
                            exerciseNames = exercises,
                            workIntervalSec = obj.optInt("workIntervalSec", 60),
                            restIntervalSec = obj.optInt("restIntervalSec", 60),
                            totalSets = obj.optInt("totalSets", 15),
                            levelLabel = obj.optString("levelLabel", "Средний уровень"),
                            isDefault = false
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun serializePresets(presets: List<WorkoutPreset>): String {
        val array = JSONArray()
        presets.forEach { preset ->
            val exArray = JSONArray()
            preset.exerciseNames.forEach { exArray.put(it) }
            val obj = JSONObject().apply {
                put("id", preset.id)
                put("name", preset.name)
                put("exerciseNames", exArray)
                put("workIntervalSec", preset.workIntervalSec)
                put("restIntervalSec", preset.restIntervalSec)
                put("totalSets", preset.totalSets)
                put("levelLabel", preset.levelLabel)
            }
            array.put(obj)
        }
        return array.toString()
    }
}
