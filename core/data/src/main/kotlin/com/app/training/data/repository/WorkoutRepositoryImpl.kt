package com.app.training.data.repository

import com.app.training.data.local.db.dao.WorkoutResultDao
import com.app.training.data.local.db.entity.WorkoutResultEntity
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WorkoutRepositoryImpl(
    private val workoutResultDao: WorkoutResultDao
) : WorkoutRepository {

    override fun getAllWorkouts(): Flow<List<WorkoutResult>> =
        workoutResultDao.getAllWorkouts().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun saveWorkoutResult(result: WorkoutResult): Long =
        workoutResultDao.insertWorkout(WorkoutResultEntity.fromDomain(result))

    override suspend fun clearAllWorkouts() {
        workoutResultDao.deleteAllWorkouts()
    }
}
