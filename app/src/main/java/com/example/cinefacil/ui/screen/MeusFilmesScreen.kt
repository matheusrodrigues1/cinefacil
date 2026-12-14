
package com.example.cinefacil.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cinefacil.ui.viewmodel.MeusFilmesViewModel

//como os dados são exibidos?
@Composable
fun MeusFilmesScreen(
    viewModel: MeusFilmesViewModel
) {

    val uiState by viewModel.uiState.collectAsState()
    val filmesList = uiState.filmes

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        if (uiState.isLoading) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }

        } else {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {

                items(filmesList) { filme ->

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
