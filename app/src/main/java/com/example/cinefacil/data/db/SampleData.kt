package com.example.cinefacil.data.db

import com.example.cinefacil.domain.Filme

//de onde vêm os primeiros filmes?
val filmesIniciais = listOf(

    Filme(
        id = 1,
        titulo = "Toy Story",
        genero = "Animação",
        ano = 1995,
        nota = 8.3
    ),

    Filme(
        id = 2,
        titulo = "Matrix",
        genero = "Ficção científica",
        ano = 1999,
        nota = 8.7
    ),

    Filme(
        id = 3,
        titulo = "Titanic",
        genero = "Romance",
        ano = 1997,
        nota = 7.9
    ),

    Filme(
        id = 4,
        titulo = "A Origem",
        genero = "Ficção científica",
        ano = 2010,
        nota = 8.8
    ),

    Filme(
        id = 5,
        titulo = "Jurassic Park",
        genero = "Aventura",
        ano = 1993,
        nota = 8.2
    )
)
