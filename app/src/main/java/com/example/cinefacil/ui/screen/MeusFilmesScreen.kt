package com.example.cinefacil.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinefacil.ui.viewmodel.MeusFilmesViewModel

@Composable
fun MeusFilmesScreen(
    viewModel: MeusFilmesViewModel
) {
    val uiState = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Meus Filmes",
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
                Text(text = "Nenhum filme encontrado.")
            }

            else -> {
                LazyColumn {
                    items(uiState.filmes) { filme ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {
                                Text(
                                    text = filme.titulo,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(text = "Gênero: ${filme.genero}")
                                Text(text = "Ano: ${filme.ano}")
                                Text(text = "Nota: ${filme.nota}")
                            }
                        }
                    }
                }
            }
        }
    }
}