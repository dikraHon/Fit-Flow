package com.app.training.domain.model

data class WorkoutPreset(
    val id: String,
    val name: String,
    val exerciseNames: List<String> = emptyList(),
    val workIntervalSec: Int = 60,
    val restIntervalSec: Int = 60,
    val totalSets: Int = 15,
    val levelLabel: String = "Intermediate",
    val isDefault: Boolean = false
) {
    val usesAllEnabledExercises: Boolean
        get() = exerciseNames.isEmpty()

    companion object {
        const val ID_FULL_WORKOUT = "default_full"
        const val ID_BASIC_STRENGTH = "default_strength"
        const val ID_CORE = "default_core"

        val DEFAULT_PRESETS = listOf(
            WorkoutPreset(
                id = ID_FULL_WORKOUT,
                name = "Workout",
                exerciseNames = emptyList(),
                workIntervalSec = 60,
                restIntervalSec = 60,
                totalSets = 15,
                levelLabel = "Intermediate",
                isDefault = true
            ),
            WorkoutPreset(
                id = ID_BASIC_STRENGTH,
                name = "Basic Strength",
                exerciseNames = listOf("Push-ups", "Crunches"),
                workIntervalSec = 40,
                restIntervalSec = 40,
                totalSets = 15,
                levelLabel = "Intermediate",
                isDefault = true
            ),
            WorkoutPreset(
                id = ID_CORE,
                name = "Abs",
                exerciseNames = listOf("Crunches", "Plank"),
                workIntervalSec = 40,
                restIntervalSec = 40,
                totalSets = 12,
                levelLabel = "Intermediate",
                isDefault = true
            )
        )
    }
}
