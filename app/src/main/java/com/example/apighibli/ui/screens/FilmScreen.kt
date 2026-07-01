package com.example.apighibli.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.apighibli.ui.sections.FilmListSection
import com.example.apighibli.ui.viewmodel.FilmViewModel

@Composable
fun FilmScreen(
    viewModel: FilmViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getFilms()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Películas de Studio Ghibli")

        FilmListSection(
            isLoading = uiState.isLoading,
            films = uiState.films,
            errorMessage = uiState.errorMessage
        )
    }
}
