package com.example.ej1_tema4_pmdm

import android.app.Application
import android.media.SoundPool
import androidx.lifecycle.AndroidViewModel

class SoundPoolViewModel(application: Application) : AndroidViewModel(application) {
    private val soundPool = SoundPool.Builder().setMaxStreams(1).build()
    private var soundId: Int = 0

    init {
        soundId = soundPool.load(application, R.raw.fah, 1)
    }

    fun playSound() {
        soundPool.play(soundId, 1f, 1f, 1, 0, 1f)
    }
}