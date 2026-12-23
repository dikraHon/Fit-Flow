package com.app.training.domain.usecase

import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.repository.WorkoutPresetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetWorkoutPresetsUseCase(
    private val repository: WorkoutPresetRepository
) {
    operator fun invoke(): Flow<List<WorkoutPreset>> = repository.getAllPresets()
}

class GetSelectedWorkoutPresetUseCase(
    private val repository: WorkoutPresetRepository
) {
    operator fun invoke(): Flow<WorkoutPreset> = combine(
        repository.getAllPresets(),
        repository.getSelectedPresetId()
    ) { presets, selectedId ->
        presets.firstOrNull { it.id == selectedId }
            ?: presets.firstOrNull()
            ?: WorkoutPreset.DEFAULT_PRESETS.first()
    }
}

class SelectWorkoutPresetUseCase(
    private val repository: WorkoutPresetRepository
) {
    suspend operator fun invoke(presetId: String) {
        repository.selectPreset(presetId)
    }
}

class SaveWorkoutPresetUseCase(
    private val repository: WorkoutPresetRepository
) {
    suspend operator fun invoke(preset: WorkoutPreset) {
        if (preset.name.isBlank()) return
        repository.savePreset(preset.copy(name = preset.name.trim()))
    }
}

class DeleteWorkoutPresetUseCase(
    private val repository: WorkoutPresetRepository
) {
    suspend operator fun invoke(presetId: String) {
        repository.deletePreset(presetId)
    }
}
