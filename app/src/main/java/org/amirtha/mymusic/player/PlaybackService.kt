package org.amirtha.mymusic.player

import android.content.Intent
import androidx.media3.common.util.UnstableApi
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@UnstableApi
@AndroidEntryPoint
class PlaybackService : MediaSessionService() {

    @Inject
    lateinit var playerManager: MusicPlayerManager

    @Inject
    lateinit var notificationManager:
            MusicNotificationManager

    private var mediaSession: MediaSession? = null

    override fun onCreate() {
        super.onCreate()

        NotificationHelper
            .creatNotification(this)

        mediaSession = MediaSession.Builder(
            this,
            playerManager.player
        ).build()

        notificationManager.startNotification(
            this,
            playerManager
        )
    }
    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)

        // Keep service alive
    }
    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
        return mediaSession
    }

    override fun onDestroy() {
        notificationManager.stopNotification()
        mediaSession?.run {
            release()
            mediaSession = null
        }
        super.onDestroy()
    }
}