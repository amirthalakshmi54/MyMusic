package org.amirtha.mymusic.player

import android.app.Notification
import androidx.core.app.NotificationCompat
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import dagger.hilt.android.AndroidEntryPoint
import org.amirtha.mymusic.R
import javax.inject.Inject

@AndroidEntryPoint
class PlaybackService : MediaSessionService() {

    @Inject
    lateinit var playerManager: MusicPlayerManager
    private var mediaSession: MediaSession? = null


    override fun onCreate() {
        super.onCreate()
        NotificationHelper
            .creatNotification(this)
        mediaSession = MediaSession.Builder(this, playerManager.player).build()
        playerManager.player.addListener(
            object : Player.Listener {

                override fun onIsPlayingChanged(
                    isPlaying: Boolean,
                ) {

                    if (isPlaying) {
                        startForeground(
                            1,
                            createNotification()
                        )
                    } else {
                        stopForeground(STOP_FOREGROUND_DETACH)
                    }
                }
            }
        )
    }

    private fun createNotification(): Notification {

        return NotificationCompat.Builder(
            this,
            NotificationHelper.CHANNEL_ID
        )
            .setContentTitle("Now Playing")
            .setContentText(
                playerManager.currentSong?.title
                    ?: "Music"
            )
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setOngoing(true)
            .build()
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
        return mediaSession
    }

    override fun onDestroy() {
        mediaSession?.run {
            player.release()
            release()
            mediaSession = null
        }
        super.onDestroy()
    }
}