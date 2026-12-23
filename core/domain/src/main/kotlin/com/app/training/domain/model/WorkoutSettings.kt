package com.app.training.domain.model

data class WorkoutSettings(
    val pushUpsCount: Int = 15,
    val crunchesCount: Int = 15,
    val plankDurationSec: Int = 60,
    val workIntervalSec: Int = 60,
    val restIntervalSec: Int = 60,
    val totalSets: Int = 15
)
