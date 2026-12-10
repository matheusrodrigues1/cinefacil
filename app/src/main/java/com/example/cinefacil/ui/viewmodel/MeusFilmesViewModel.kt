package com.example.cinefacil.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinefacil.data.repository.FilmeRepository
import com.example.cinefacil.domain.Filme
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

data class MeusFilmesUiState(
    val filmes: List<Filme> = emptyList(),
    val carregando: Boolean = true,
    val erro: String? = null
)

class MeusFilmesViewModel(
    private val repository: FilmeRepository
) : ViewModel() {

    var uiState by mutableStateOf(MeusFilmesUiState())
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
                val filmes = repository.buscarFilmesLocais()

                uiState = MeusFilmesUiState(
                    filmes = filmes,
                    carregando = false
                )

            } catch (e: Exception) {
                uiState = MeusFilmesUiState(
                    carregando = false,
                    erro = e.message ?: "Erro ao carregar filmes."
                )
            }
        }
    }
}