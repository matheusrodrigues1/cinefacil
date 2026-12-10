package com.example.cinefacil.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinefacil.data.repository.FilmeRepository
import com.example.cinefacil.data.api.FilmeApiResponse
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

data class FilmesOnlineUiState(
    val filmes: List<FilmeApiResponse> = emptyList(),
    val carregando: Boolean = true,
    val erro: String? = null
)

class FilmesOnlineViewModel(
    private val repository: FilmeRepository
) : ViewModel() {

    var uiState by mutableStateOf(FilmesOnlineUiState())
        private set

    init {
        carregarFilmes()
    }

    private fun carregarFilmes() {
        viewModelScope.launch {
            uiState = uiState.copy(
                carregando = true,
                erro = null
            )

            try {
                val filmes = repository.buscarFilmesOnline()

                uiState = FilmesOnlineUiState(
                    filmes = filmes,
                    carregando = false
                )

            } catch (e: Exception) {
                uiState = FilmesOnlineUiState(
                    carregando = false,
                    erro = e.message ?: "Erro ao consultar a API."
                )
            }
        }
    }
}