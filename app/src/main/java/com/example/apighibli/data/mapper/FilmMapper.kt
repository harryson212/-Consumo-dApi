package com.example.apighibli.data.mapper

import com.example.apighibli.data.remote.dto.FilmDto
import com.example.apighibli.domain.model.Film

/**
 * El mapper convierte esto: FilmDto -> Film
 * DTO es para la API. Domain model es para tu app.
 */
fun FilmDto.toDomain(): Film {
    return Film(
        id = id,
        title = title,
        originalTitle = originalTitle,
        description = description,
        director = director,
        releaseDate = releaseDate,
        runningTime = runningTime,
        rtScore = rtScore,
        image = image.orEmpty()
    )
}
