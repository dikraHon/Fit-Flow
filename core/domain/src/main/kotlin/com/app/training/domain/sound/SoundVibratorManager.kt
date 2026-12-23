package com.app.training.domain.sound

interface SoundVibratorManager {
    fun playRestCountdownSound()
    fun playWorkCountdownSoundAndVibrate()
    fun release() = Unit
}
