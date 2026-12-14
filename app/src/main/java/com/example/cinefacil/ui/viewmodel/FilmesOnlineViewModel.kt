
package com.example.cinefacil.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinefacil.data.repository.FilmeRepository
import com.example.cinefacil.data.api.FilmeApiResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FilmesOnlineViewModel(
    private val filmeRepository: FilmeRepository
) : ViewModel() {

    private val _uiState: MutableStateFlow<FilmesOnlineUiState> = MutableStateFlow(FilmesOnlineUiState())

    val uiState = _uiState.asStateFlow()

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {

            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true,
                    errorMsg = null
                )
            }

            try {
                val filmes = filmeRepository.buscarFilmesOnline()

                _uiState.update { currentState ->
                    currentState.copy(
                        filmes = filmes,
                        isLoading = false
                    )
                }

            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = false,
                        errorMsg = "Erro ao consultar a API!"
                    )
                }
            }
        }
    }
}
