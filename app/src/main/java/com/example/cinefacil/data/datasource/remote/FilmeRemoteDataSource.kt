package com.example.cinefacil.data.datasource.remote

import com.example.cinefacil.data.api.FilmeApi
import com.example.cinefacil.data.api.FilmeApiResponse

//como o Repository acessa o Retrofit?
class FilmeRemoteDataSource(
    private val filmeApi: FilmeApi
) {
    suspend fun buscarFilmes(): List<FilmeApiResponse> {
        return filmeApi.buscarFilmes()
    }
}