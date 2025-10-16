package com.example.musicapp.models

import java.io.Serializable

data class Album(
    val title: String,
    val artist: String,
    val description: String,
    val image: String,
    val id: String
) : Serializable