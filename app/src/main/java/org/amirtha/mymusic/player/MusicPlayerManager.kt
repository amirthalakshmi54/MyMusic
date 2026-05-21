package org.amirtha.mymusic.player

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.amirtha.mymusic.domain.model.Song
import javax.inject.Inject

class MusicPlayerManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    val player: ExoPlayer by lazy {
        ExoPlayer.Builder(context).build().apply {

            setAudioAttributes(
                androidx.media3.common.AudioAttributes.Builder()
                    .setContentType(
                        androidx.media3.common.C.AUDIO_CONTENT_TYPE_MUSIC
                    )
                    .setUsage(
                        androidx.media3.common.C.USAGE_MEDIA
                    )
                    .build(),
                true
            )

            setHandleAudioBecomingNoisy(true)
        }
    }
    private var _playerState = MutableStateFlow(PlayerUiState())
    val playerState: StateFlow<PlayerUiState> = _playerState

    var currentSong: Song? = null
        private set


    init {
        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                super.onIsPlayingChanged(isPlaying)
                _playerState.value = _playerState.value.copy(
                    isPlaying = isPlaying
                )
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                updateProgress()
            }
        })
    }

    fun playSong(song: Song) {
        currentSong = song
        val mediaItem = MediaItem.fromUri(song.uri)
        player.setMediaItem(mediaItem)
        player.prepare()
        player.play()
        updateProgress()
    }

    fun resume() {
        player.play()
    }

    fun pause() {
        player.pause()
    }

    fun seekTo(position: Long) {
        player.seekTo(position)
        updateProgress()
    }

    fun updateProgress() {
        val safeDuration =
            if (player.duration > 0)
                player.duration
            else
                0L

        _playerState.value =
            _playerState.value.copy(
                currentPosition =
                    player.currentPosition,

                duration = safeDuration
            )
    }

    fun isPlaying(): Boolean {
        return player.isPlaying
    }
}