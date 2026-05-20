package org.amirtha.mymusic.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import org.amirtha.mymusic.data.repository.MusicRepository
import org.amirtha.mymusic.domain.model.Song
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MusicRepository,
) : ViewModel() {

    val songs = mutableStateListOf<Song>()

    var isLoading by mutableStateOf(false)
    fun loadSongs() {
        isLoading = true
        songs.clear()
        songs.addAll(repository.getSongs())
        isLoading = false
    }
}