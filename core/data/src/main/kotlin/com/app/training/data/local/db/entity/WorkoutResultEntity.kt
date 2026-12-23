package com.app.training.data.local.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.app.training.domain.model.WorkoutResult

@Entity(tableName = "workout_results")
data class WorkoutResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateMillis: Long,
    val durationSeconds: Int,
    val totalSets: Int,
    val completedSets: Int,
    val totalPushUps: Int,
    val totalCrunches: Int,
    val totalPlankSeconds: Int,
    val bonusSeconds: Int,
    val xpEarned: Int,
    val hasFailedExercises: Boolean = false
) {
    fun toDomain(): WorkoutResult = WorkoutResult(
        id = id,
        dateMillis = dateMillis,
        durationSeconds = durationSeconds,
        totalSets = totalSets,
        completedSets = completedSets,
        totalPushUps = totalPushUps,
        totalCrunches = totalCrunches,
        totalPlankSeconds = totalPlankSeconds,
        bonusSeconds = bonusSeconds,
        xpEarned = xpEarned,
        hasFailedExercises = hasFailedExercises
    )

    companion object {
        fun fromDomain(model: WorkoutResult): WorkoutResultEntity = WorkoutResultEntity(
            id = model.id,
            dateMillis = model.dateMillis,
            durationSeconds = model.durationSeconds,
            totalSets = model.totalSets,
            completedSets = model.completedSets,
            totalPushUps = model.totalPushUps,
            totalCrunches = model.totalCrunches,
            totalPlankSeconds = model.totalPlankSeconds,
            bonusSeconds = model.bonusSeconds,
            xpEarned = model.xpEarned,
            hasFailedExercises = model.hasFailedExercises
        )
    }
}
