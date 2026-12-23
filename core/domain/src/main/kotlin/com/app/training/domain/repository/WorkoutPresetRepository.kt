package com.app.training.domain.repository

import com.app.training.domain.model.WorkoutPreset
import kotlinx.coroutines.flow.Flow

interface WorkoutPresetRepository {
    fun getAllPresets(): Flow<List<WorkoutPreset>>
    fun getSelectedPresetId(): Flow<String>
    suspend fun selectPreset(id: String)
    suspend fun savePreset(preset: WorkoutPreset)
    suspend fun deletePreset(id: String)
}
