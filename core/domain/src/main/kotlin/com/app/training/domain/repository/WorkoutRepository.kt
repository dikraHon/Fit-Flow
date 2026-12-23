package com.app.training.domain.repository

import com.app.training.domain.model.WorkoutResult
import kotlinx.coroutines.flow.Flow

interface WorkoutRepository {
    fun getAllWorkouts(): Flow<List<WorkoutResult>>
    suspend fun saveWorkoutResult(result: WorkoutResult): Long
    suspend fun clearAllWorkouts()
}
