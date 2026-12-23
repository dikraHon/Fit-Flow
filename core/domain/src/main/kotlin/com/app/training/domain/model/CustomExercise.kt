package com.app.training.domain.model

data class CustomExercise(
    val id: Long = 0,
    val name: String,
    val isRepetitions: Boolean = true,
    val targetValue: Int = 15,
    val isEnabled: Boolean = true,
    val isDefault: Boolean = false
) {
    val isTimeBased: Boolean
        get() = !isRepetitions ||
            name.contains("plank", ignoreCase = true) ||
            name.contains("sec", ignoreCase = true) ||
            name.contains("hold", ignoreCase = true) ||
            name.contains("time", ignoreCase = true)

    val targetText: String
        get() = if (isRepetitions) "$targetValue reps" else "$targetValue sec hold"

    companion object {
        val DEFAULT_EXERCISES = listOf(
            CustomExercise(id = 1, name = "Push-ups", isRepetitions = true, targetValue = 15, isEnabled = true, isDefault = true),
            CustomExercise(id = 2, name = "Crunches", isRepetitions = true, targetValue = 15, isEnabled = true, isDefault = true),
            CustomExercise(id = 3, name = "Plank", isRepetitions = false, targetValue = 60, isEnabled = true, isDefault = true)
        )
    }
}
