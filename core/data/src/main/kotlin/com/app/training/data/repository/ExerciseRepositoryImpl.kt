package com.app.training.data.repository

import com.app.training.data.local.db.dao.CustomExerciseDao
import com.app.training.data.local.db.entity.CustomExerciseEntity
import com.app.training.domain.model.CustomExercise
import com.app.training.domain.repository.ExerciseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

class ExerciseRepositoryImpl(
    private val customExerciseDao: CustomExerciseDao
) : ExerciseRepository {

    private suspend fun ensureDefaultsInitialized() {
        if (customExerciseDao.getExerciseCount() == 0) {
            val defaults = CustomExercise.DEFAULT_EXERCISES.map { CustomExerciseEntity.fromDomain(it) }
            customExerciseDao.insertAll(defaults)
        }
    }

    override fun getAllExercises(): Flow<List<CustomExercise>> =
        customExerciseDao.getAllExercises()
            .onStart { ensureDefaultsInitialized() }
            .map { list -> list.map { it.toDomain() } }

    override fun getEnabledExercises(): Flow<List<CustomExercise>> =
        customExerciseDao.getEnabledExercises()
            .onStart { ensureDefaultsInitialized() }
            .map { list -> list.map { it.toDomain() } }

    override suspend fun saveExercise(exercise: CustomExercise): Long {
        ensureDefaultsInitialized()
        return customExerciseDao.insertExercise(CustomExerciseEntity.fromDomain(exercise))
    }

    override suspend fun toggleExerciseEnabled(id: Long, isEnabled: Boolean) {
        customExerciseDao.toggleExerciseEnabled(id, isEnabled)
    }

    override suspend fun updateTargetValue(id: Long, newTarget: Int) {
        customExerciseDao.updateTargetValue(id, newTarget)
    }

    override suspend fun deleteExercise(id: Long) {
        customExerciseDao.deleteExercise(id)
    }

    override suspend fun incrementEnabledExercisesDifficulty() {
        val enabledList = getEnabledExercises().first()
        for (exercise in enabledList) {
            val increment = if (exercise.isTimeBased) 5 else 1
            updateTargetValue(exercise.id, exercise.targetValue + increment)
        }
    }
}
