package org.amirtha.mymusic.player

data class PlayerUiState(
    val isPlaying: Boolean = false,
    val duration: Long = 0L,
    val currentPosition: Long = 0L,
)