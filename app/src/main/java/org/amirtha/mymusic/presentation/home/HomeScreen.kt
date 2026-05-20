package org.amirtha.mymusic.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
) {

    val songs = viewModel.songs

    Scaffold { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {

            items(songs) { song ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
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