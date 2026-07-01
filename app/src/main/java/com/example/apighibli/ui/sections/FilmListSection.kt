package com.example.apighibli.ui.sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.apighibli.domain.model.Film
import com.example.apighibli.ui.components.ErrorView
import com.example.apighibli.ui.components.FilmCard
import com.example.apighibli.ui.components.LoadingView

@Composable
fun FilmListSection(
    isLoading: Boolean,
    films: List<Film>,
    errorMessage: String?
) {
    when {
        isLoading -> {
            LoadingView()
        }

        errorMessage != null -> {
            ErrorView(message = errorMessage)
        }

        else -> {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(films) { film ->
                    FilmCard(film = film)
                }
            }
        }
    }
}
