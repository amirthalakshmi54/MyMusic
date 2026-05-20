package org.amirtha.mymusic.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
) {

    val songs = viewModel.songs
    val currentSong by viewModel.currentSong

    Scaffold { padding ->


        Column(modifier = Modifier.padding(padding)) {
            currentSong?.let {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Now Playing")
                        Text(it.title)
                        Text(it.artist)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Button(onClick = { viewModel.pauseSong() }) {
                                Text("Pause")
                            }
                            Button(onClick = { viewModel.playSong(it) }) {
                                Text("Play")
                            }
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