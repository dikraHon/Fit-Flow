package com.app.training.domain

import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.repository.WorkoutRepository
import com.app.training.domain.usecase.GetTodayWorkoutsUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneOffset

class GetTodayWorkoutsUseCaseTest {

    @Test
    fun filtersOnlyTodayWorkoutsUsingInjectedTimeProvider() = runBlocking {
        val fixedZone = ZoneOffset.UTC
        val today = LocalDate.of(2026, 12, 23)
        val todayMillis = today.atStartOfDay(fixedZone).plusHours(10).toInstant().toEpochMilli()
        val yesterdayMillis = today.minusDays(1).atStartOfDay(fixedZone).plusHours(20).toInstant().toEpochMilli()

        val fakeTimeProvider = object : TimeProvider {
            override fun currentTimeMillis(): Long = todayMillis
            override fun zoneId() = fixedZone
        }

        val fakeRepository = object : WorkoutRepository {
            override fun getAllWorkouts(): Flow<List<WorkoutResult>> = flowOf(
                listOf(
                    WorkoutResult(id = 1, dateMillis = todayMillis, completedSets = 5),
                    WorkoutResult(id = 2, dateMillis = yesterdayMillis, completedSets = 10)
                )
            )
            override suspend fun saveWorkoutResult(result: WorkoutResult): Long = result.id
            override suspend fun clearAllWorkouts() = Unit
        }

        val result = GetTodayWorkoutsUseCase(fakeRepository, fakeTimeProvider)().first()
        assertEquals(1, result.size)
        assertEquals(1L, result.first().id)
    }
}
