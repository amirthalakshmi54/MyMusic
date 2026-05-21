package org.amirtha.mymusic.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.amirtha.mymusic.data.repository.MusicRepository
import org.amirtha.mymusic.domain.model.Song
import org.amirtha.mymusic.player.MusicPlayerManager
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MusicRepository,
    private val playerManager: MusicPlayerManager,
) : ViewModel() {

    val songs = mutableStateListOf<Song>()
    val currentSong = mutableStateOf<Song?>(null)
    var isLoading by mutableStateOf(false)

    val currentPosition: StateFlow<Long> = playerManager.currentPositon
    val duration: StateFlow<Long> = playerManager.duration


    init {
        startProgressUpdater()
    }

    private fun startProgressUpdater() {
        viewModelScope.launch {
            while (true) {
                playerManager.updateProgress()
                delay(500)
            }
        }
    }

    fun loadSongs() {
        isLoading = true
        songs.clear()
        songs.addAll(repository.getSongs())
        isLoading = false
    }

    fun playSong(song: Song) {
        currentSong.value = song
        playerManager.playSong(song)
    }

    fun pauseSong() {
        playerManager.pause()
    }

    fun resumeSong() {
        playerManager.resume()
    }

    fun seekTo(position: Float) {
        playerManager.seekTo(position.toLong())
    }
    fun isPlaying(): Boolean {
        return playerManager.isPlaying()
    }

    override fun onCleared() {
        super.onCleared()
        playerManager.release()
    }
}