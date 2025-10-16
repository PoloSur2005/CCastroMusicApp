package com.example.musicapp.repository

import com.example.musicapp.models.Album
import com.example.musicapp.network.RetrofitClient
import retrofit2.Response

class AlbumRepository {
    private val api = RetrofitClient.api

    suspend fun fetchAlbums(): Response<List<Album>> = api.getAlbums()
    suspend fun fetchAlbumById(id: String): Response<Album> = api.getAlbum(id)
}
