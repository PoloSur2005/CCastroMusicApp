package com.example.musicapp.network

import com.example.musicapp.models.Album
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("api/albums")
    suspend fun getAlbums(): Response<List<Album>>

    @GET("api/albums/{id}")
    suspend fun getAlbum(@Path("id") id: String): Response<Album>
}
