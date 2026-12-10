package com.example.cinefacil.data.api

import retrofit2.http.GET

data class FilmeApiResponse(
    val title: String = ""
)
interface FilmeApi {
    @GET("movies/action-adventure")
    suspend fun buscarFilmes(): List<FilmeApiResponse>
}
