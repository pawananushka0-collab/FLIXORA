package com.flixora.app.data

data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val posterUrl: String,
    val backdropUrl: String,
    val releaseYear: Int,
    val rating: Double,
    val genres: List<String>,
    val type: ContentType,
    val featured: Boolean = false
)

enum class ContentType {
    MOVIE,
    SERIES
}
