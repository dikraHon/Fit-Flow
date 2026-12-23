package com.app.training.data.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.app.training.core.common.time.TimeProvider
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.reminder.WorkoutReminderScheduler
import java.time.Instant

class AlarmWorkoutReminderScheduler(
    private val context: Context,
    private val timeProvider: TimeProvider
) : WorkoutReminderScheduler {

    private val alarmManager: AlarmManager?
        get() = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager

    override fun schedule(settings: ReminderSettings) {
        if (!settings.isEnabled) {
            cancel()
            return
        }
        val triggerAtMillis = computeNextTriggerMillis(
            settings = settings,
            nowMillis = timeProvider.currentTimeMillis(),
            zoneId = timeProvider.zoneId(),
            forceNextInterval = false
        ) ?: return

        scheduleAlarm(triggerAtMillis)
    }

    override fun scheduleNextAfterFire(settings: ReminderSettings) {
        if (!settings.isEnabled) {
            cancel()
            return
        }
        val triggerAtMillis = computeNextTriggerMillis(
            settings = settings,
            nowMillis = timeProvider.currentTimeMillis(),
            zoneId = timeProvider.zoneId(),
            forceNextInterval = true
        ) ?: return

        scheduleAlarm(triggerAtMillis)
    }

    override fun cancel() {
        val pendingIntent = buildPendingIntent(flags = PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE)
            ?: return
        alarmManager?.cancel(pendingIntent)
        pendingIntent.cancel()
    }

    private fun scheduleAlarm(triggerAtMillis: Long) {
        val pendingIntent = buildPendingIntent(flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            ?: return
        try {
            alarmManager?.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerAtMillis,
                pendingIntent
            )
        } catch (_: SecurityException) {
            // Ignored on restricted devices
        }
    }

    private fun buildPendingIntent(flags: Int): PendingIntent? {
        val intent = Intent(context, WorkoutReminderReceiver::class.java).apply {
            action = ACTION_TRIGGER_WORKOUT_REMINDER
        }
        return PendingIntent.getBroadcast(context, REQUEST_CODE, intent, flags)
    }

    companion object {
        const val ACTION_TRIGGER_WORKOUT_REMINDER = "com.app.training.action.WORKOUT_REMINDER"
        private const val REQUEST_CODE = 4201

        fun computeNextTriggerMillis(
            settings: ReminderSettings,
            nowMillis: Long,
            zoneId: java.time.ZoneId,
            forceNextInterval: Boolean
        ): Long? {
            val intervalDays = settings.frequency.intervalDays ?: return null
            val nowZoned = Instant.ofEpochMilli(nowMillis).atZone(zoneId)
            var candidate = nowZoned
                .withHour(settings.hour.coerceIn(0, 23))
                .withMinute(settings.minute.coerceIn(0, 59))
                .withSecond(0)
                .withNano(0)

            if (forceNextInterval) {
                candidate = candidate.plusDays(intervalDays)
            } else if (!candidate.isAfter(nowZoned)) {
                candidate = candidate.plusDays(1)
            }
            return candidate.toInstant().toEpochMilli()
        }
    }
}
