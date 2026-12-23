package com.app.training.domain

import com.app.training.domain.model.WorkoutPreset
import com.app.training.domain.repository.WorkoutPresetRepository
import com.app.training.domain.usecase.DeleteWorkoutPresetUseCase
import com.app.training.domain.usecase.GetSelectedWorkoutPresetUseCase
import com.app.training.domain.usecase.SaveWorkoutPresetUseCase
import com.app.training.domain.usecase.SelectWorkoutPresetUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class WorkoutPresetUseCasesTest {

    @Test
    fun selectsSavesAndDeletesCustomWorkoutPresets() = runBlocking {
        val presetsFlow = MutableStateFlow(WorkoutPreset.DEFAULT_PRESETS)
        val selectedFlow = MutableStateFlow(WorkoutPreset.ID_FULL_WORKOUT)

        val repo = object : WorkoutPresetRepository {
            override fun getAllPresets(): Flow<List<WorkoutPreset>> = presetsFlow
            override fun getSelectedPresetId(): Flow<String> = selectedFlow
            override suspend fun selectPreset(id: String) {
                selectedFlow.value = id
            }
            override suspend fun savePreset(preset: WorkoutPreset) {
                presetsFlow.value = presetsFlow.value + preset
                selectedFlow.value = preset.id
            }
            override suspend fun deletePreset(id: String) {
                presetsFlow.value = presetsFlow.value.filterNot { it.id == id }
                if (selectedFlow.value == id) {
                    selectedFlow.value = WorkoutPreset.ID_FULL_WORKOUT
                }
            }
        }

        val getSelected = GetSelectedWorkoutPresetUseCase(repo)
        val select = SelectWorkoutPresetUseCase(repo)
        val save = SaveWorkoutPresetUseCase(repo)
        val delete = DeleteWorkoutPresetUseCase(repo)

        assertEquals(WorkoutPreset.ID_FULL_WORKOUT, getSelected().first().id)

        select(WorkoutPreset.ID_BASIC_STRENGTH)
        assertEquals("Базовая силовая", getSelected().first().name)

        val custom = WorkoutPreset(
            id = "custom_1",
            name = "  Утренняя  ",
            exerciseNames = listOf("Отжимания", "Планка"),
            workIntervalSec = 45,
            totalSets = 10
        )
        save(custom)
        assertEquals("Утренняя", getSelected().first().name)

        delete("custom_1")
        assertEquals(WorkoutPreset.ID_FULL_WORKOUT, getSelected().first().id)
    }
}
