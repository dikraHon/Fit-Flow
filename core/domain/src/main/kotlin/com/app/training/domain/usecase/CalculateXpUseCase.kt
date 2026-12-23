package com.app.training.domain.usecase

import com.app.training.domain.model.WorkoutResult

class CalculateXpUseCase {
    operator fun invoke(result: WorkoutResult): Int {
        // Base time XP: 1 XP for every 15 seconds worked
        val timeXp = result.durationSeconds / 15

        // Exercise volume XP
        val pushUpsXp = (result.totalPushUps * 0.34).toInt()      // ~1 XP per 3 push-ups
        val crunchesXp = (result.totalCrunches * 0.25).toInt()    // ~1 XP per 4 crunches
        val plankXp = (result.totalPlankSeconds * 0.1).toInt()    // ~1 XP per 10 sec plank

        // Bonus time XP (from "Next" skips with > 1 min remaining)
        val bonusXp = result.bonusSeconds / 20

        // Completion bonus for completing all planned sets
        val completionBonus = if (result.completedSets >= result.totalSets && result.totalSets > 0) 30 else 0

        val totalCalculated = timeXp + pushUpsXp + crunchesXp + plankXp + bonusXp + completionBonus
        return totalCalculated.coerceAtLeast(5)
    }
}
