package com.app.training.domain.model

enum class ReminderFrequency(val intervalDays: Long?) {
    OFF(null),
    DAILY(1L),
    EVERY_OTHER_DAY(2L)
}

data class ReminderSettings(
    val frequency: ReminderFrequency = ReminderFrequency.OFF,
    val hour: Int = 19,
    val minute: Int = 0
) {
    val isEnabled: Boolean
        get() = frequency != ReminderFrequency.OFF

    val formattedTime: String
        get() = "%02d:%02d".format(hour.coerceIn(0, 23), minute.coerceIn(0, 59))
}
