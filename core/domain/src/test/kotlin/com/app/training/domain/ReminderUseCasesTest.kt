package com.app.training.domain

import com.app.training.domain.model.ReminderFrequency
import com.app.training.domain.model.ReminderSettings
import com.app.training.domain.reminder.WorkoutReminderScheduler
import com.app.training.domain.repository.ReminderRepository
import com.app.training.domain.usecase.GetReminderSettingsUseCase
import com.app.training.domain.usecase.UpdateReminderSettingsUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReminderUseCasesTest {

    @Test
    fun schedulesDailyOrEveryOtherDayAndCancelsWhenOff() = runBlocking {
        val state = MutableStateFlow(ReminderSettings())
        var lastScheduled: ReminderSettings? = null
        var cancelCalls = 0

        val repo = object : ReminderRepository {
            override fun getReminderSettings(): Flow<ReminderSettings> = state
            override suspend fun saveReminderSettings(settings: ReminderSettings) {
                state.value = settings
            }
        }
        val scheduler = object : WorkoutReminderScheduler {
            override fun schedule(settings: ReminderSettings) {
                lastScheduled = settings
            }
            override fun scheduleNextAfterFire(settings: ReminderSettings) {
                lastScheduled = settings
            }
            override fun cancel() {
                cancelCalls++
            }
        }

        val getUseCase = GetReminderSettingsUseCase(repo)
        val updateUseCase = UpdateReminderSettingsUseCase(repo, scheduler)

        assertFalse(getUseCase().first().isEnabled)

        val daily = ReminderSettings(frequency = ReminderFrequency.DAILY, hour = 8, minute = 30)
        updateUseCase(daily)
        assertTrue(getUseCase().first().isEnabled)
        assertEquals(daily, lastScheduled)
        assertEquals("08:30", getUseCase().first().formattedTime)

        val everyOther = ReminderSettings(frequency = ReminderFrequency.EVERY_OTHER_DAY, hour = 20, minute = 15)
        updateUseCase(everyOther)
        assertEquals(everyOther, lastScheduled)
        assertEquals(2L, everyOther.frequency.intervalDays)

        updateUseCase(ReminderSettings(frequency = ReminderFrequency.OFF, hour = 20, minute = 15))
        assertFalse(getUseCase().first().isEnabled)
        assertEquals(1, cancelCalls)
    }
}
