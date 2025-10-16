package com.example.musicapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.musicapp.screens.components.MiniPlayer
import com.example.musicapp.viewmodel.DetailViewModel

@Composable
fun DetailScreen(
    albumId: String,
    onBack: () -> Unit,
    viewModel: DetailViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val album by viewModel.album.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(albumId) {
        viewModel.loadAlbum(albumId)
    }

    var isPlaying by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(bottom = 84.dp)) {
            // header image with scrim
            album?.let {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(24.dp))
                ) {
                    AsyncImage(model = it.image, contentDescription = null, modifier = Modifier.fillMaxSize())
                    Box(modifier = Modifier.matchParentSize().background(
                        Brush.verticalGradient(listOf(Color(0x77000000), Color(0xAA6B2DFF)))
                    ))
                    Column(modifier = Modifier.align(Alignment.BottomStart).padding(20.dp)) {
                        Text(it.title, style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.ExtraBold)
                        Text(it.artist, color = Color.White.copy(alpha = 0.9f))
                        Spacer(Modifier.height(12.dp))
                        Row {
                            Button(onClick = { isPlaying = true }, shape = CircleShape) { Text("▶") }
                            Spacer(Modifier.width(8.dp))
                            Button(onClick = { /* shuffle */ }, shape = CircleShape) { Text("⤾") }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                // About card
                Card(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp) // ✅ CORREGIDO
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("About this album", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(it.description)
                    }
                }

                Spacer(Modifier.height(12.dp))
                // Artist chip
                Row(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Surface(shape = RoundedCornerShape(20.dp), color = Color(0xFFF0E9FF)) {
                        Text("Artist: ${it.artist}", modifier = Modifier.padding(8.dp))
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Tracks list (10 fictitious)
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(10) { idx ->
                        val title = "${it.title} • Track ${idx + 1}"
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // ✅ CORREGIDO
                        ) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(model = it.image, contentDescription = null, modifier = Modifier.size(56.dp).clip(RoundedCornerShape(8.dp)))
                                Spacer(Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(title, fontWeight = FontWeight.Bold)
                                    Text(it.artist, color = Color.Gray)
                                }
                                IconButton(onClick = { /* menu */ }) {
                                    Icon(Icons.Default.MoreVert, contentDescription = null)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Mini player
        MiniPlayer(
            album = album,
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
