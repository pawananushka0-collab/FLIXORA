package com.flixora.app.data

object MovieRepository {

    private val movies = listOf(
        Movie(
            id = "inception",
            title = "Inception",
            description = "A skilled thief enters dreams to steal secrets.",
            posterUrl = "https://image.tmdb.org/t/p/w500/oYuLEt3zVCKq57qu2F8dT7NIa6f.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/8ZTVqvKDQ8emSGUEMjsS4yHAwrp.jpg",
            releaseYear = 2010,
            rating = 8.8,
            genres = listOf("Sci-Fi", "Action", "Thriller"),
            type = ContentType.MOVIE,
            featured = true
        ),
        Movie(
            id = "interstellar",
            title = "Interstellar",
            description = "Explorers travel beyond our galaxy to find a future for humanity.",
            posterUrl = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/xJHokMbljvjADYdit5fK5VQsXEG.jpg",
            releaseYear = 2014,
            rating = 8.7,
            genres = listOf("Sci-Fi", "Drama", "Adventure"),
            type = ContentType.MOVIE
        ),
        Movie(
            id = "dark-knight",
            title = "The Dark Knight",
            description = "Batman faces a dangerous criminal in Gotham City.",
            posterUrl = "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/hqkIcbrOHL86UncnHIsHVcVmzue.jpg",
            releaseYear = 2008,
            rating = 9.0,
            genres = listOf("Action", "Crime", "Drama"),
            type = ContentType.MOVIE
        ),
        Movie(
            id = "dune-part-two",
            title = "Dune: Part Two",
            description = "Paul Atreides continues his journey across the desert planet.",
            posterUrl = "https://image.tmdb.org/t/p/w500/1pdfLvkbY9ohJlCjQH2CZjjYVvJ.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/1pdfLvkbY9ohJlCjQH2CZjjYVvJ.jpg",
            releaseYear = 2024,
            rating = 8.5,
            genres = listOf("Sci-Fi", "Adventure"),
            type = ContentType.MOVIE
        ),
        Movie(
            id = "spider-verse",
            title = "Spider-Man: Across the Spider-Verse",
            description = "Miles Morales explores a multiverse of Spider heroes.",
            posterUrl = "https://image.tmdb.org/t/p/w500/8Vt6mWEReuy4Of61Lnj5XjGV8ou.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/4HodYYKEIsGOdinkGi2Ucz6X9i0.jpg",
            releaseYear = 2023,
            rating = 8.6,
            genres = listOf("Animation", "Action", "Adventure"),
            type = ContentType.MOVIE
        ),
        Movie(
            id = "oppenheimer",
            title = "Oppenheimer",
            description = "The story of the scientist behind a world-changing project.",
            posterUrl = "https://image.tmdb.org/t/p/w500/ptpr0kGAckfQkJeJIt8st5dglvd.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/fm6KqXpk3M2HVveHwCrBSSBaO0V.jpg",
            releaseYear = 2023,
            rating = 8.3,
            genres = listOf("Drama", "History"),
            type = ContentType.MOVIE
        ),

        // TV SERIES
        Movie(
            id = "stranger-things",
            title = "Stranger Things",
            description = "A group of friends uncover mysterious events in their small town.",
            posterUrl = "https://image.tmdb.org/t/p/w500/x2LSRK2Cm7MZhjluni1msVJ3wDF.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/56v2KjBlU4XaOv9rVYEQypROD7P.jpg",
            releaseYear = 2016,
            rating = 8.7,
            genres = listOf("Sci-Fi", "Horror", "Drama"),
            type = ContentType.SERIES
        ),
        Movie(
            id = "wednesday",
            title = "Wednesday",
            description = "Wednesday Addams investigates strange mysteries at Nevermore Academy.",
            posterUrl = "https://image.tmdb.org/t/p/w500/9PFonBhy4cQy7Jz20NpMygczOkv.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/iHSwvRVsRyxpX7FE7GbviaDvgGZ.jpg",
            releaseYear = 2022,
            rating = 8.0,
            genres = listOf("Mystery", "Comedy", "Fantasy"),
            type = ContentType.SERIES
        ),
        Movie(
            id = "dark",
            title = "Dark",
            description = "A missing child reveals secrets connecting four families across time.",
            posterUrl = "https://image.tmdb.org/t/p/w500/apbrbWs8M9lyOpJYU5WXrpFbk1Z.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/3lBDg3i6nn5R2NKFCybJNrb6MR.jpg",
            releaseYear = 2017,
            rating = 8.7,
            genres = listOf("Mystery", "Sci-Fi", "Thriller"),
            type = ContentType.SERIES
        ),
        Movie(
            id = "the-witcher",
            title = "The Witcher",
            description = "A monster hunter navigates a dangerous world of magic and destiny.",
            posterUrl = "https://image.tmdb.org/t/p/w500/7vjaCdMw15FEbXyLQTVa04URsPm.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/w1280/jBJWaqoSCiARWtfV0GlqHrcdidd.jpg",
            releaseYear = 2019,
            rating = 8.0,
            genres = listOf("Fantasy", "Action", "Adventure"),
            type = ContentType.SERIES
        )
    )

    fun getAll(): List<Movie> = movies

    fun getMovies(): List<Movie> =
        movies.filter { it.type == ContentType.MOVIE }

    fun getSeries(): List<Movie> =
        movies.filter { it.type == ContentType.SERIES }

    fun getFeatured(): Movie? =
        movies.firstOrNull { it.featured }

    fun search(query: String): List<Movie> =
        movies.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.genres.any { genre ->
                genre.contains(query, ignoreCase = true)
            }
        }

    fun getById(id: String): Movie? =
        movies.firstOrNull { it.id == id }

    fun getTopRated(): List<Movie> =
        movies.sortedByDescending { it.rating }
}
