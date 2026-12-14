package com.example.cinefacil.ui.viewmodel

import com.example.cinefacil.data.api.FilmeApiResponse

data class FilmesOnlineUiState(
    val filmes: List<FilmeApiResponse> = emptyList(),
    val isLoading: Boolean = true,
    val errorMsg: String? = null
)