package com.app.training.domain.usecase

import com.app.training.domain.model.WorkoutResult

class CalculateXpUseCase {
    operator fun invoke(result: WorkoutResult): Int {
        val timeXp = result.durationSeconds / 15

        val pushUpsXp = (result.totalPushUps * 0.34).toInt()
        val crunchesXp = (result.totalCrunches * 0.25).toInt()
        val plankXp = (result.totalPlankSeconds * 0.1).toInt()

        val bonusXp = result.bonusSeconds / 20

        val completionBonus = if (result.completedSets >= result.totalSets && result.totalSets > 0) 30 else 0

        val totalCalculated = timeXp + pushUpsXp + crunchesXp + plankXp + bonusXp + completionBonus
        return totalCalculated.coerceAtLeast(5)
    }
}
