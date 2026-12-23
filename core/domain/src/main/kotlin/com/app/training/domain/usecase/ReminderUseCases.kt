package com.app.training.domain.usecase

import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.reminder.WorkoutReminderScheduler
import com.app.training.domain.repository.ReminderRepository
import kotlinx.coroutines.flow.Flow

class GetReminderSettingsUseCase(
    private val reminderRepository: ReminderRepository
) {
    operator fun invoke(): Flow<ReminderSettings> = reminderRepository.getReminderSettings()
}

class UpdateReminderSettingsUseCase(
    private val reminderRepository: ReminderRepository,
    private val reminderScheduler: WorkoutReminderScheduler
) {
    suspend operator fun invoke(settings: ReminderSettings) {
        val normalized = settings.copy(
            hour = settings.hour.coerceIn(0, 23),
            minute = settings.minute.coerceIn(0, 59)
        )
        reminderRepository.saveReminderSettings(normalized)
        if (normalized.isEnabled) {
            reminderScheduler.schedule(normalized)
        } else {
            reminderScheduler.cancel()
        }
    }
}
