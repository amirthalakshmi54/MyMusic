package org.amirtha.mymusic.player

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.qualifiers.ApplicationContext
import org.amirtha.mymusic.domain.model.Song
import javax.inject.Inject
import javax.inject.Singleton

class MusicPlayerManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    private var player = ExoPlayer.Builder(context).build()

    var currentSong: Song? = null
        private set

    fun playSong(song: Song) {
        currentSong = song
        val mediaItem = MediaItem.fromUri(song.uri)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
    }

    fun resume() {
        player.play()
    }

    fun pause() {
        player.pause()
    }

    fun isPlaying(): Boolean {
        return player.isPlaying
    }

    fun release() {
        player.release()
    }
}