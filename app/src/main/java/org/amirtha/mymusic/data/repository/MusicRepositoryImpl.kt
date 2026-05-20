package org.amirtha.mymusic.data.repository

import org.amirtha.mymusic.data.local.MusicScanner
import org.amirtha.mymusic.domain.model.Song
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val scanner: MusicScanner
) : MusicRepository {

    override fun getSongs(): List<Song> {
        return scanner.getAllSongs()
    }
}