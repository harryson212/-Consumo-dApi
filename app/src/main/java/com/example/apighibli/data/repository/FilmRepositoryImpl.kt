package com.example.apighibli.data.repository

import com.example.apighibli.data.mapper.toDomain
import com.example.apighibli.data.remote.api.FilmApiService
import com.example.apighibli.domain.model.Film
import com.example.apighibli.domain.repository.FilmRepository
import javax.inject.Inject


class FilmRepositoryImpl @Inject constructor(
    private val api: FilmApiService
) : FilmRepository {

    override suspend fun getFilms(): List<Film> {
        val response = api.getFilms()
        return response.map { filmDto -> filmDto.toDomain() }
    }
}
