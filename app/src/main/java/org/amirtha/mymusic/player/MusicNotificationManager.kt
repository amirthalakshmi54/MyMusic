package org.amirtha.mymusic.player

import android.app.Notification
import androidx.core.app.NotificationCompat
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.PlayerNotificationManager
import dagger.hilt.android.qualifiers.ApplicationContext
import org.amirtha.mymusic.R
import javax.inject.Inject
import javax.inject.Singleton
import android.content.Context

@UnstableApi
@Singleton
class MusicNotificationManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    private var notificationManager:
            PlayerNotificationManager? = null

    fun startNotification(
        service: PlaybackService,
        playerManager: MusicPlayerManager,
    ) {

        if (notificationManager != null)
            return

        notificationManager =
            PlayerNotificationManager.Builder(
                context,
                1,
                NotificationHelper.CHANNEL_ID
            )
                .setNotificationListener(
                    object :
                        PlayerNotificationManager.NotificationListener {

                        override fun onNotificationPosted(
                            notificationId: Int,
                            notification: Notification,
                            ongoing: Boolean,
                        ) {

                            if (ongoing) {

                                service.startForeground(
                                    notificationId,
                                    notification
                                )
                            }
                        }

                        override fun onNotificationCancelled(
                            notificationId: Int,
                            dismissedByUser: Boolean,
                        ) {

                            service.stopForeground(
                                true
                            )

                            service.stopSelf()
                        }
                    }
                )
                .setChannelNameResourceId(
                    R.string.app_name
                )
                .setChannelDescriptionResourceId(
                    R.string.app_name
                )
                .build()

        notificationManager?.setPlayer(
            playerManager.player
        )

        notificationManager?.setUseNextAction(true)

        notificationManager?.setUsePreviousAction(true)

        notificationManager?.setUseFastForwardAction(false)

        notificationManager?.setUseRewindAction(false)

        notificationManager?.setPriority(
            NotificationCompat.PRIORITY_LOW
        )
    }

    fun stopNotification() {

        notificationManager?.setPlayer(null)

        notificationManager = null
    }
}