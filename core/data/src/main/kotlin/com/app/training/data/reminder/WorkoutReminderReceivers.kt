package com.app.training.data.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.app.training.domain.reminder.WorkoutReminderScheduler
import com.app.training.domain.repository.ReminderRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class WorkoutReminderReceiver : BroadcastReceiver(), KoinComponent {

    private val reminderRepository: ReminderRepository by inject()
    private val reminderScheduler: WorkoutReminderScheduler by inject()
    private val notifier: WorkoutReminderNotifier by inject()

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != AlarmWorkoutReminderScheduler.ACTION_TRIGGER_WORKOUT_REMINDER) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val settings = reminderRepository.getReminderSettings().first()
                if (settings.isEnabled) {
                    notifier.showReminderNotification()
                    reminderScheduler.scheduleNextAfterFire(settings)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}

class WorkoutReminderBootReceiver : BroadcastReceiver(), KoinComponent {

    private val reminderRepository: ReminderRepository by inject()
    private val reminderScheduler: WorkoutReminderScheduler by inject()

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_BOOT_COMPLETED) return
        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val settings = reminderRepository.getReminderSettings().first()
                if (settings.isEnabled) {
                    reminderScheduler.schedule(settings)
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
