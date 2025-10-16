package com.example.musicapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.musicapp.models.Album
import com.example.musicapp.screens.components.AlbumCard
import com.example.musicapp.screens.components.MiniPlayer
import com.example.musicapp.screens.components.RecentlyPlayedItem
import com.example.musicapp.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    onAlbumClick: (String) -> Unit,
    viewModel: HomeViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val albums by viewModel.albums.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    var currentPlaying by remember { mutableStateOf<Album?>(null) }
    var isPlaying by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 84.dp)) {

            // Header gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.horizontalGradient(listOf(Color(0xFF7C4DFF), Color(0xFF9C6BFF)))
                    )
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Good Morning!", color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text("Claudio Castro", color = Color.White, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.headlineMedium)
                }
            }

            Spacer(Modifier.height(8.dp))

            // Albums LazyRow
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Albums", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) // ✅ CORREGIDO
                Text("See more", color = Color(0xFF7C4DFF))
            }

            Spacer(Modifier.height(8.dp))

            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(albums.size) { idx ->
                    val album = albums[idx]
                    AlbumCard(album = album, onClick = {
                        onAlbumClick(album.id)
                    }, onPlayClick = {
                        currentPlaying = album
                        isPlaying = !isPlaying
                    })
                }
            }

            Spacer(Modifier.height(12.dp))

            // Recently played
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Recently Played", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) // ✅ CORREGIDO
                Text("See more", color = Color(0xFF7C4DFF))
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(albums.size) { idx ->
                    val album = albums[idx]
                    RecentlyPlayedItem(album = album, onClick = {
                        // open detail
                        onAlbumClick(album.id)
                    }, onThreeDot = { /* acciones */ })
                }
            }
        }

        // Mini player (fixed bottom)
        MiniPlayer(
            album = currentPlaying ?: albums.firstOrNull(),
            isPlaying = isPlaying,
            onTogglePlay = { isPlaying = !isPlaying },
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        if (loading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
        if (error != null) {
            Text("Error: $error", color = Color.Red, modifier = Modifier.align(Alignment.Center))
        }
    }
}