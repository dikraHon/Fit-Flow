package com.app.training.domain.model

data class WorkoutResult(
    val id: Long = 0,
    val dateMillis: Long = 0L,
    val durationSeconds: Int = 0,
    val totalSets: Int = 15,
    val completedSets: Int = 0,
    val totalPushUps: Int = 0,
    val totalCrunches: Int = 0,
    val totalPlankSeconds: Int = 0,
    val bonusSeconds: Int = 0,
    val xpEarned: Int = 0,
    val hasFailedExercises: Boolean = false
)
