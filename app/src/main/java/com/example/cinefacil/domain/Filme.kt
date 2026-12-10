package com.example.cinefacil.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "filmes")
data class Filme(
    @PrimaryKey
    val id: Int,
    val titulo: String,
    val genero: String,
    val ano: Int,
    val nota: Double
)
