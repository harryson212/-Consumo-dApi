package com.example.apighibli.domain.repository

import com.example.apighibli.domain.model.Film


interface FilmRepository {

    suspend fun getFilms(): List<Film>
}
