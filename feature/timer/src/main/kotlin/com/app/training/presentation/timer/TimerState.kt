package com.app.training.presentation.timer

import com.app.training.domain.model.WorkoutResult
import com.app.training.domain.model.WorkoutSettings

data class TimerState(
    val settings: WorkoutSettings = WorkoutSettings(),
    val currentSet: Int = 1,
    val isWorkInterval: Boolean = true,
    val currentExerciseName: String = "Отжимания",
    val targetText: String = "",
    val nextExerciseText: String = "",
    val intervalRemainingSeconds: Int = 60,
    val intervalTotalSeconds: Int = 60,
    val overallElapsedSeconds: Int = 0,
    val overallTotalSeconds: Int = 1800,
    val bonusSeconds: Int = 0,
    val isPaused: Boolean = false,
    val isFinished: Boolean = false,
    val completedPushUpsSets: Int = 0,
    val completedCrunchesSets: Int = 0,
    val completedPlankSets: Int = 0,
    val savedResult: WorkoutResult? = null,
    val hasAnyFailedExercise: Boolean = false,
    val currentRestExerciseCompleted: Boolean = true,
    val lastExerciseCompletedName: String = ""
)
