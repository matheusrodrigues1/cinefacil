package com.example.cinefacil.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinefacil.ui.viewmodel.FilmesOnlineViewModel

@Composable
fun FilmesOnlineScreen(
    viewModel: FilmesOnlineViewModel
) {
    val uiState = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Filmes Online",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {
            uiState.carregando -> {
                CircularProgressIndicator()
            }

            uiState.erro != null -> {
                Text(text = uiState.erro)
            }

            uiState.filmes.isEmpty() -> {
                Text(text = "Nenhum filme encontrado na API.")
            }

            else -> {
                LazyColumn {
                    items(uiState.filmes) { filme ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                        ) {
                            Text(
                                text = filme.title,
                                modifier = Modifier.padding(16.dp),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }
    }
}