package com.example.apighibli.ui.viewmodel

import com.example.apighibli.domain.model.Film


data class FilmUiState(
    val isLoading: Boolean = false,
    val films: List<Film> = emptyList(),
    val errorMessage: String? = null
)
