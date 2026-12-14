package com.example.cinefacil.data.repository

import com.example.cinefacil.data.datasource.local.FilmeLocalDataSource
import com.example.cinefacil.data.datasource.remote.FilmeRemoteDataSource
import com.example.cinefacil.data.db.filmesIniciais
import com.example.cinefacil.data.api.FilmeApiResponse
import com.example.cinefacil.domain.Filme

//quando ele usa o banco e quando usa a API?
class FilmeRepository(
    private val localDataSource: FilmeLocalDataSource,
    private val remoteDataSource: FilmeRemoteDataSource
) {
    suspend fun buscarFilmesLocais(): List<Filme> {
        var filmes = localDataSource.buscarTodos()

        if (filmes.isEmpty()) {
            localDataSource.inserirTodos(filmesIniciais)
            filmes = localDataSource.buscarTodos()
        }
        return filmes
    }
    suspend fun buscarFilmesOnline(): List<FilmeApiResponse> {
        return remoteDataSource.buscarFilmes()
    }
}