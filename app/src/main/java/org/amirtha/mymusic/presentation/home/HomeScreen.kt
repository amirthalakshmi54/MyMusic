package org.amirtha.mymusic.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.amirtha.mymusic.core.toTime

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
) {

    val songs = viewModel.songs
    val currentSong by viewModel.currentSong
    val playerState by viewModel.playerState.collectAsState()
    val safeDuration =
        if (playerState.duration > 0)
            playerState.duration
        else
            1L

    val safePosition =
        playerState.currentPosition
            .coerceAtMost(safeDuration)

    Scaffold { padding ->


        Column(modifier = Modifier.padding(padding)) {
            currentSong?.let { song ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Now Playing",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(song.title)

                        Text(
                            song.artist,
                            fontSize = 12.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Slider(
                            value = safePosition.toFloat(),
                            onValueChange = {
                                viewModel.seekTo(it)
                            },
                            valueRange = 0f..safeDuration.toFloat()
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Text(playerState.currentPosition.toTime())

                            Text(playerState.duration.toTime())
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {

                                if (playerState.isPlaying) {
                                    viewModel.pauseSong()
                                } else {
                                    viewModel.resumeSong()
                                }
                            }
                        ) {

                            Text(
                                if (playerState.isPlaying)
                                    "Pause"
                                else
                                    "Play"
                            )
                        }
                    }
                }
            }

            LazyColumn(modifier = Modifier.padding(padding)) {

                items(songs) { song ->

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(
                                onClick = { viewModel.playSong(song) }
                            )
                            .padding(16.dp)
                    ) {

                        Text(song.title)

                        Text(
                            song.artist,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}