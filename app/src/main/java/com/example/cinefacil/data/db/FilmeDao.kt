package com.example.cinefacil.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.cinefacil.domain.Filme

//como o aplicativo consulta os filmes?
@Dao
interface FilmeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirTodos(filmes: List<Filme>)
    @Query("SELECT * FROM filmes")
    suspend fun buscarTodos(): List<Filme>
}
