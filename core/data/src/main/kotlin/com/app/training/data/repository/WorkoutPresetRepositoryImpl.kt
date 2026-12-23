package com.app.training.data.repository

import com.app.training.data.local.datastore.WorkoutPresetDataStore
import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.repository.WorkoutPresetRepository
import kotlinx.coroutines.flow.Flow

class WorkoutPresetRepositoryImpl(
    private val presetDataStore: WorkoutPresetDataStore
) : WorkoutPresetRepository {

    override fun getAllPresets(): Flow<List<WorkoutPreset>> = presetDataStore.allPresetsFlow

    override fun getSelectedPresetId(): Flow<String> = presetDataStore.selectedPresetIdFlow

    override suspend fun selectPreset(id: String) {
        presetDataStore.selectPreset(id)
    }

    override suspend fun savePreset(preset: WorkoutPreset) {
        presetDataStore.saveCustomPreset(preset)
    }

    override suspend fun deletePreset(id: String) {
        presetDataStore.deleteCustomPreset(id)
    }
}
