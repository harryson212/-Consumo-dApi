package com.example.apighibli.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass


@JsonClass(generateAdapter = true)
data class FilmDto(
    @Json(name = "id")
    val id: String,

    @Json(name = "title")
    val title: String,

    @Json(name = "original_title")
    val originalTitle: String,

    @Json(name = "description")
    val description: String,

    @Json(name = "director")
    val director: String,

    @Json(name = "producer")
    val producer: String,

    @Json(name = "release_date")
    val releaseDate: String,

    @Json(name = "running_time")
    val runningTime: String,

    @Json(name = "rt_score")
    val rtScore: String,

    @Json(name = "image")
    val image: String?,

    @Json(name = "movie_banner")
    val movieBanner: String?
)
