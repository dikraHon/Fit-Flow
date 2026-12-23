package com.app.training.data.sound

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import com.app.training.domain.sound.SoundVibratorManager

class SoundVibratorManagerImpl(
    private val context: Context
) : SoundVibratorManager {

    private var toneGenerator: ToneGenerator? = null

    private fun getOrCreateToneGenerator(): ToneGenerator? {
        if (toneGenerator == null) {
            toneGenerator = try {
                ToneGenerator(AudioManager.STREAM_MUSIC, 80)
            } catch (_: Exception) {
                null
            }
        }
        return toneGenerator
    }

    private val vibrator: Vibrator? by lazy {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
        } catch (_: Exception) {
            null
        }
    }

    override fun playRestCountdownSound() {
        try {
            getOrCreateToneGenerator()?.startTone(ToneGenerator.TONE_PROP_BEEP, 120)
        } catch (_: Exception) { }
    }

    override fun playWorkCountdownSoundAndVibrate() {
        try {
            getOrCreateToneGenerator()?.startTone(ToneGenerator.TONE_PROP_BEEP2, 150)
        } catch (_: Exception) { }

        try {
            if (vibrator?.hasVibrator() == true) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(VibrationEffect.createOneShot(150, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator?.vibrate(150)
                }
            }
        } catch (_: Exception) { }
    }

    override fun release() {
        try {
            toneGenerator?.release()
        } catch (_: Exception) { }
        toneGenerator = null
    }
}
