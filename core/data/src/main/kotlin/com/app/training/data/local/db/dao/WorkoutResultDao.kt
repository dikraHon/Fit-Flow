package com.app.training.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.app.training.data.local.db.entity.WorkoutResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutResultDao {
    @Query("SELECT * FROM workout_results ORDER BY dateMillis DESC")
    fun getAllWorkouts(): Flow<List<WorkoutResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(workout: WorkoutResultEntity): Long

    @Query("DELETE FROM workout_results")
    suspend fun deleteAllWorkouts()
}
