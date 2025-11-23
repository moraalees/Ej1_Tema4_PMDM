package com.example.ej1_tema4_pmdm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer

class VideoPlayerViewModel(application: Application) : AndroidViewModel(application) {

    val player: ExoPlayer = ExoPlayer.Builder(application)
        .setHandleAudioBecomingNoisy(true)
        .build()

    fun load(url: String) {
        val item = MediaItem.fromUri(url)
        player.setMediaItem(item)
        player.prepare()
        player.playWhenReady = false
    }

    fun play() = player.play()
    fun pause() = player.pause()

    override fun onCleared() {
        player.release()
        super.onCleared()
    }
}