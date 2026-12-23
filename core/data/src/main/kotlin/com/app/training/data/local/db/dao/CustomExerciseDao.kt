package com.app.training.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.training.data.local.db.entity.CustomExerciseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomExerciseDao {
    @Query("SELECT * FROM custom_exercises ORDER BY id ASC")
    fun getAllExercises(): Flow<List<CustomExerciseEntity>>

    @Query("SELECT * FROM custom_exercises WHERE isEnabled = 1 ORDER BY id ASC")
    fun getEnabledExercises(): Flow<List<CustomExerciseEntity>>

    @Query("SELECT COUNT(*) FROM custom_exercises")
    suspend fun getExerciseCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercise(exercise: CustomExerciseEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(exercises: List<CustomExerciseEntity>)

    @Query("UPDATE custom_exercises SET isEnabled = :isEnabled WHERE id = :id")
    suspend fun toggleExerciseEnabled(id: Long, isEnabled: Boolean)

    @Query("UPDATE custom_exercises SET targetValue = :newTarget WHERE id = :id")
    suspend fun updateTargetValue(id: Long, newTarget: Int)

    @Query("DELETE FROM custom_exercises WHERE id = :id")
    suspend fun deleteExercise(id: Long)
}
