package com.example.cinefacil.data.datasource.local

import com.example.cinefacil.data.db.FilmeDao
import com.example.cinefacil.domain.Filme

//como o Repository acessa o Room?
class FilmeLocalDataSource(
    private val filmeDao: FilmeDao
) {
    suspend fun buscarTodos(): List<Filme> {
        return filmeDao.buscarTodos()
    }
    suspend fun inserirTodos(filmes: List<Filme>) {
        filmeDao.inserirTodos(filmes)
    }
}