package com.app.training.domain.usecase

import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetTodayWorkoutsUseCase(
    private val workoutRepository: WorkoutRepository,
    private val timeProvider: TimeProvider
) {
    operator fun invoke(): Flow<List<WorkoutResult>> {
        return workoutRepository.getAllWorkouts().map { history ->
            val today = timeProvider.today()
            history.filter { workout ->
                timeProvider.toLocalDate(workout.dateMillis) == today
            }
        }
    }
}
