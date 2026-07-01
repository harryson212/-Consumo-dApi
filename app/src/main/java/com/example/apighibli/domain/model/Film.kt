package com.example.apighibli.domain.model


data class Film(
    val id: String,
    val title: String,
    val originalTitle: String,
    val description: String,
    val director: String,
    val releaseDate: String,
    val runningTime: String,
    val rtScore: String,
    val image: String
)
