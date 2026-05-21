package org.amirtha.mymusic.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import org.amirtha.mymusic.data.local.MusicScanner
import org.amirtha.mymusic.data.repository.MusicRepository
import org.amirtha.mymusic.data.repository.MusicRepositoryImpl
import org.amirtha.mymusic.player.MusicNotificationManager
import org.amirtha.mymusic.player.MusicPlayerManager
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideMusicRepository(
        scanner: MusicScanner
    ): MusicRepository {
        return MusicRepositoryImpl(scanner)
    }

    @Provides
    @Singleton
    fun provideMusicPlayerManager(
        @ApplicationContext context: Context
    ): MusicPlayerManager {
        return MusicPlayerManager(context)
    }

    @Provides
    @Singleton
    fun provideMusicNotificationManager(
        @ApplicationContext context: Context
    ): MusicNotificationManager {

        return MusicNotificationManager(context)
    }
}