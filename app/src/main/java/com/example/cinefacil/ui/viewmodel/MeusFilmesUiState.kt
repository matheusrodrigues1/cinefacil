package com.example.cinefacil.ui.viewmodel

import com.example.cinefacil.domain.Filme

data class MeusFilmesUiState(
    val filmes: List<Filme> = emptyList(),
    val isLoading: Boolean = true,
    val errorMsg: String? = null
)