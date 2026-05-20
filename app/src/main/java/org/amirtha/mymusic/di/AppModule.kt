package org.amirtha.mymusic.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.amirtha.mymusic.data.local.MusicScanner
import org.amirtha.mymusic.data.repository.MusicRepository
import org.amirtha.mymusic.data.repository.MusicRepositoryImpl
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
}