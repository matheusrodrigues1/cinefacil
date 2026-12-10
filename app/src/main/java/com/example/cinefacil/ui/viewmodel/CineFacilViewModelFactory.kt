package com.example.cinefacil.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.cinefacil.data.repository.FilmeRepository

class CineFacilViewModelFactory(
    private val repository: FilmeRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return when {
            modelClass.isAssignableFrom(MeusFilmesViewModel::class.java) -> {
                MeusFilmesViewModel(repository) as T
            }

            modelClass.isAssignableFrom(FilmesOnlineViewModel::class.java) -> {
                FilmesOnlineViewModel(repository) as T
            }

            else -> throw IllegalArgumentException(
                "ViewModel desconhecido"
            )
        }
    }
}