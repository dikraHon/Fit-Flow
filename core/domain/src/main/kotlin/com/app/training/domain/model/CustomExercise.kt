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
            name.contains("планка", ignoreCase = true) ||
            name.contains("сек", ignoreCase = true) ||
            name.contains("выдержк", ignoreCase = true) ||
            name.contains("время", ignoreCase = true)

    val targetText: String
        get() = if (isRepetitions) "$targetValue повторений" else "$targetValue сек. выдержки"

    companion object {
        val DEFAULT_EXERCISES = listOf(
            CustomExercise(id = 1, name = "Отжимания", isRepetitions = true, targetValue = 15, isEnabled = true, isDefault = true),
            CustomExercise(id = 2, name = "Скручивания", isRepetitions = true, targetValue = 15, isEnabled = true, isDefault = true),
            CustomExercise(id = 3, name = "Планка", isRepetitions = false, targetValue = 60, isEnabled = true, isDefault = true)
        )
    }
}
