package org.amirtha.mymusic.player

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.amirtha.mymusic.domain.model.Song
import javax.inject.Inject
import javax.inject.Singleton

class MusicPlayerManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    private var player = ExoPlayer.Builder(context).build()

    private var _currentPosition = MutableStateFlow(0L)
    val currentPositon: StateFlow<Long> = _currentPosition

    private var _duration = MutableStateFlow(0L)
    val duration: StateFlow<Long> = _duration

    var currentSong: Song? = null
        private set

    fun playSong(song: Song) {
        currentSong = song
        val mediaItem = MediaItem.fromUri(song.uri)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
        _duration.value = player.duration
    }

    fun resume() {
        player.play()
    }

    fun pause() {
        player.pause()
    }

    fun seekTo(position: Long) {
        player.seekTo(position)
    }

    fun updateProgress() {
        _currentPosition.value = player.currentPosition
        _duration.value =
            if (
                player.duration > 0 &&
                player.duration != Long.MIN_VALUE
            ) {
                player.duration
            } else {
                0L
            }
    }

    fun isPlaying(): Boolean {
        return player.isPlaying
    }

    fun release() {
        player.release()
    }
}