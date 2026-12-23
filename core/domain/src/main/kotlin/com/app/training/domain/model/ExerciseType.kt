package com.app.training.domain.model

enum class ExerciseType(
    val titleRu: String,
    val isRepetitionBased: Boolean
) {
    PUSH_UPS("Отжимания", true),
    CRUNCHES("Скручивания", true),
    PLANK("Планка", false),
    REST("Отдых", false);

    companion object {
        fun forSet(setIndex: Int): ExerciseType {
            return when ((setIndex - 1) % 3) {
                0 -> PUSH_UPS
                1 -> CRUNCHES
                2 -> PLANK
                else -> PUSH_UPS
            }
        }
    }
}
