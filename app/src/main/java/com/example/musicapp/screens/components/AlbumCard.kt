package com.example.musicapp.screens.components


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.musicapp.models.Album
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
fun AlbumCard(album: Album, onClick: () -> Unit, onPlayClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp), // ✅ CORREGIDO
        modifier = Modifier
            .size(width = 260.dp, height = 160.dp)
            .clickable { onClick() }
    ) {
        Box {
            AsyncImage(model = album.image, contentDescription = album.title, modifier = Modifier.fillMaxSize())
            Box(modifier = Modifier.matchParentSize().background(Brush.verticalGradient(listOf(Color(0x00000000), Color(0xCC4A2EFF)))))
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(12.dp)) {
                Text(album.title, color = Color.White, fontWeight = FontWeight.Bold)
                Text(album.artist, color = Color.White.copy(alpha = 0.9f))
            }
            // circular play button
            Surface(modifier = Modifier.align(Alignment.CenterEnd).padding(end = 12.dp), shape = CircleShape, color = Color.White.copy(alpha = 0.9f)) {
                IconButton(onClick = onPlayClick) {
                    Text("▶")
                }
            }
        }
    }
}