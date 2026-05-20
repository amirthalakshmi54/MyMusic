package org.amirtha.mymusic.data.repository

import org.amirtha.mymusic.domain.model.Song

interface MusicRepository {
    fun getSongs(): List<Song>
}