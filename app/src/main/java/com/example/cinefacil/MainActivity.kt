package com.example.cinefacil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.cinefacil.data.db.DatabaseHelper
import com.example.cinefacil.data.api.RetrofitHelper
import com.example.cinefacil.data.datasource.local.FilmeLocalDataSource
import com.example.cinefacil.data.datasource.remote.FilmeRemoteDataSource
import com.example.cinefacil.data.repository.FilmeRepository

import com.example.cinefacil.ui.screen.MeusFilmesScreen
import com.example.cinefacil.ui.screen.FilmesOnlineScreen

import com.example.cinefacil.ui.viewmodel.CineFacilViewModelFactory
import com.example.cinefacil.ui.viewmodel.MeusFilmesViewModel
import com.example.cinefacil.ui.viewmodel.FilmesOnlineViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CineFacilApp()
            }
        }
    }
}

@Composable
fun CineFacilApp() {

    val context = LocalContext.current

    var telaAtual by remember {
        mutableStateOf("local")
    }

    val repository = remember {
        val database = DatabaseHelper.getInstance(context)

        FilmeRepository(
            localDataSource = FilmeLocalDataSource(
                database.filmeDao()
            ),
            remoteDataSource = FilmeRemoteDataSource(
                RetrofitHelper.filmeApi
            )
        )
    }

    val factory = remember {
        CineFacilViewModelFactory(repository)
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {

            Button(
                onClick = {
                    telaAtual = "local"
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
            ) {
                Text("Meus Filmes")
            }

            Button(
                onClick = {
                    telaAtual = "online"
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(4.dp)
            ) {
                Text("Filmes Online")
            }
        }

        when (telaAtual) {

            "local" -> {
                val viewModel: MeusFilmesViewModel =
                    viewModel(factory = factory)

                MeusFilmesScreen(viewModel)
            }

            "online" -> {
                val viewModel: FilmesOnlineViewModel =
                    viewModel(factory = factory)

                FilmesOnlineScreen(viewModel)
            }
        }
    }
}