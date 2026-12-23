package com.app.training.domain.reminder

import com.app.training.domain.model.ReminderSettings

interface WorkoutReminderScheduler {
    fun schedule(settings: ReminderSettings)
    fun scheduleNextAfterFire(settings: ReminderSettings)
    fun cancel()
}
