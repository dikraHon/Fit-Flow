package com.app.training.domain.model

enum class ExerciseType(
    val title: String,
    val isRepetitionBased: Boolean
) {
    PUSH_UPS("Push-ups", true),
    CRUNCHES("Crunches", true),
    PLANK("Plank", false),
    REST("Rest", false);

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
