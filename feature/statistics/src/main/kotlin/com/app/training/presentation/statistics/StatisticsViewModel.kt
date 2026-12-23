package com.app.training.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.UserProgress
import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.usecase.GetUserProfileUseCase
import com.app.training.domain.usecase.GetUserProgressUseCase
import com.app.training.domain.usecase.GetWorkoutHistoryUseCase
import com.app.training.domain.usecase.ResetAllProgressUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate

data class DayActivity(
    val label: String,
    val count: Int,
    val date: LocalDate
)

data class StatisticsUiState(
    val userName: String = "",
    val userProgress: UserProgress = UserProgress(),
    val workoutHistory: List<WorkoutResult> = emptyList(),
    val totalWorkoutsCount: Int = 0,
    val uniqueDaysCount: Int = 0,
    val totalDurationSeconds: Int = 0,
    val totalPushUps: Int = 0,
    val totalCrunches: Int = 0,
    val totalPlankSeconds: Int = 0,
    val weeklyActivity: List<DayActivity> = emptyList()
)

class StatisticsViewModel(
    getUserProfileUseCase: GetUserProfileUseCase,
    getUserProgressUseCase: GetUserProgressUseCase,
    getWorkoutHistoryUseCase: GetWorkoutHistoryUseCase,
    private val resetAllProgressUseCase: ResetAllProgressUseCase,
    private val timeProvider: TimeProvider
) : ViewModel() {

    val uiState: StateFlow<StatisticsUiState> = combine(
        getUserProfileUseCase(),
        getUserProgressUseCase(),
        getWorkoutHistoryUseCase()
    ) { profile, progress, history ->
        val totalCount = history.size
        val uniqueDays = history.map { timeProvider.toLocalDate(it.dateMillis) }.distinct().size
        val totalDuration = history.sumOf { it.durationSeconds }
        val totalPushUps = history.sumOf { it.totalPushUps }
        val totalCrunches = history.sumOf { it.totalCrunches }
        val totalPlankSec = history.sumOf { it.totalPlankSeconds }
        val weekly = calculateWeeklyActivity(history)

        StatisticsUiState(
            userName = profile.name,
            userProgress = progress,
            workoutHistory = history,
            totalWorkoutsCount = totalCount,
            uniqueDaysCount = uniqueDays,
            totalDurationSeconds = totalDuration,
            totalPushUps = totalPushUps,
            totalCrunches = totalCrunches,
            totalPlankSeconds = totalPlankSec,
            weeklyActivity = weekly
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StatisticsUiState()
    )

    fun resetAllProgress() {
        viewModelScope.launch {
            resetAllProgressUseCase()
        }
    }

    private fun calculateWeeklyActivity(history: List<WorkoutResult>): List<DayActivity> {
        val today = timeProvider.today()
        val last7Days = (6 downTo 0).map { today.minusDays(it.toLong()) }

        return last7Days.map { day ->
            val count = history.count { workout ->
                timeProvider.toLocalDate(workout.dateMillis) == day
            }
            DayActivity(
                label = getShortDayLabel(day.dayOfWeek),
                count = count,
                date = day
            )
        }
    }

    private fun getShortDayLabel(dayOfWeek: DayOfWeek): String = when (dayOfWeek) {
        DayOfWeek.MONDAY -> "Mon"
        DayOfWeek.TUESDAY -> "Tue"
        DayOfWeek.WEDNESDAY -> "Wed"
        DayOfWeek.THURSDAY -> "Thu"
        DayOfWeek.FRIDAY -> "Fri"
        DayOfWeek.SATURDAY -> "Sat"
        DayOfWeek.SUNDAY -> "Sun"
    }
}
