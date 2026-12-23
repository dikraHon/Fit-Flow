package com.app.training.presentation.timer.components

import java.util.Locale

internal fun formatRestDuration(seconds: Int): String {
    return if (seconds >= 60 && seconds % 60 == 0) {
        "${seconds / 60} min"
    } else {
        "$seconds sec"
    }
}

internal fun formatTime(seconds: Int): String {
    val mins = seconds / 60
    val secs = seconds % 60
    return String.format(Locale.getDefault(), "%02d:%02d", mins, secs)
}
