package com.app.training.domain.repository

import com.app.training.domain.model.CustomExercise
import kotlinx.coroutines.flow.Flow

interface ExerciseRepository {
    fun getAllExercises(): Flow<List<CustomExercise>>
    fun getEnabledExercises(): Flow<List<CustomExercise>>
    suspend fun saveExercise(exercise: CustomExercise): Long
    suspend fun toggleExerciseEnabled(id: Long, isEnabled: Boolean)
    suspend fun updateTargetValue(id: Long, newTarget: Int)
    suspend fun deleteExercise(id: Long)
    suspend fun incrementEnabledExercisesDifficulty()
}
