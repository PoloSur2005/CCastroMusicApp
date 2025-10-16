package com.example.musicapp.screens.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import coil.compose.AsyncImage
import com.example.musicapp.models.Album
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
fun MiniPlayer(album: Album?, isPlaying: Boolean, onTogglePlay: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .padding(12.dp)
            .fillMaxWidth()
            .height(72.dp),
        shape = RoundedCornerShape(24.dp),
        color = Color(0xFF2D063E),
        shadowElevation = 8.dp // ✅ CORREGIDO (en Surface se usa shadowElevation)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 12.dp)) {
            if (album != null) {
                AsyncImage(model = album.image, contentDescription = album.title, modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)))
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(album.title, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(album.artist, color = Color.White.copy(alpha = 0.8f))
                }
            } else {
                Spacer(Modifier.weight(1f))
            }
            IconButton(onClick = onTogglePlay) {
                Text(if (isPlaying) "⏸" else "▶", color = Color.White)
            }
        }
    }
}