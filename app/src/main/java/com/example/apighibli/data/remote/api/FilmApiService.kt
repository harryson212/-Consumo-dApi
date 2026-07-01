package com.example.apighibli.data.remote.api

import com.example.apighibli.data.remote.dto.FilmDto
import retrofit2.http.GET


interface FilmApiService {

    @GET("films")
    suspend fun getFilms(): List<FilmDto>
}
