package com.example.apighibli.domain.usecase

import com.example.apighibli.domain.model.Film
import com.example.apighibli.domain.repository.FilmRepository
import javax.inject.Inject


class GetFilmsUseCase @Inject constructor(
    private val repository: FilmRepository
) {
    suspend operator fun invoke(): List<Film> {
        return repository.getFilms()
    }
}
