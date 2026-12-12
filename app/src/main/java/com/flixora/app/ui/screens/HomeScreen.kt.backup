package com.flixora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.flixora.app.data.Movie
import com.flixora.app.data.MovieRepository
import com.flixora.app.ui.components.MoviePoster
import com.flixora.app.ui.theme.*

@Composable
fun HomeScreen(
    onMovieClick: (Movie) -> Unit,
    modifier: Modifier = Modifier
) {
    var search by remember { mutableStateOf("") }

    val allMovies = MovieRepository.getAll()
    val featured = MovieRepository.getFeatured()

    val searchResults = MovieRepository.search(search)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(FlixoraBlack),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "FLIXORA",
                        color = FlixoraRed,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp
                    )
                    Text(
                        "YOUR WORLD OF CINEMA",
                        color = FlixoraGrey,
                        fontSize = 9.sp,
                        letterSpacing = 2.sp
                    )
                }

                Icon(
                    Icons.Default.NotificationsNone,
                    contentDescription = "Notifications",
                    tint = Color.White
                )
            }
        }

        item {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                placeholder = {
                    Text("Search movies and series...")
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = FlixoraRed,
                    unfocusedBorderColor = FlixoraMuted,
                    focusedContainerColor = FlixoraSurface,
                    unfocusedContainerColor = FlixoraSurface,
                    cursorColor = FlixoraRed
                )
            )
            Spacer(Modifier.height(22.dp))
        }

        if (search.isBlank()) {
            if (featured != null) {
                item {
                    FeaturedMovie(
                        movie = featured,
                        onClick = { onMovieClick(featured) }
                    )
                    Spacer(Modifier.height(25.dp))
                }
            }

            item {
                MovieSection(
                    title = "TRENDING NOW",
                    movies = allMovies,
                    onMovieClick = onMovieClick
                )
            }

            item {
                MovieSection(
                    title = "TOP RATED",
                    movies = MovieRepository.getTopRated(),
                    onMovieClick = onMovieClick
                )
            }

            item {
                MovieSection(
                    title = "SCI-FI COLLECTION",
                    movies = allMovies.filter {
                        it.genres.contains("Sci-Fi")
                    },
                    onMovieClick = onMovieClick
                )
            }
        } else {
            item {
                MovieSection(
                    title = "SEARCH RESULTS",
                    movies = searchResults,
                    onMovieClick = onMovieClick
                )
            }
        }
    }
}

@Composable
private fun FeaturedMovie(
    movie: Movie,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(390.dp)
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = movie.backdropUrl,
            contentDescription = movie.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color(0x99000000),
                            FlixoraBlack
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                "FLIXORA ORIGINAL PICK",
                color = FlixoraRed,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                movie.title.uppercase(),
                color = Color.White,
                fontSize = 31.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(Modifier.height(7.dp))

            Text(
                "${movie.releaseYear}  •  ⭐ ${movie.rating}",
                color = Color.White,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                movie.description,
                color = Color.LightGray,
                fontSize = 12.sp,
                maxLines = 2
            )

            Spacer(Modifier.height(15.dp))

            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = FlixoraRed
                ),
                shape = RoundedCornerShape(7.dp)
            ) {
                Text("EXPLORE")
            }
        }
    }
}

@Composable
private fun MovieSection(
    title: String,
    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit
) {
    Column(
        modifier = Modifier.padding(bottom = 25.dp)
    ) {
        Text(
            title,
            color = FlixoraWhite,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(
                start = 18.dp,
                bottom = 13.dp
            )
        )

        if (movies.isEmpty()) {
            Text(
                "No movies found.",
                color = FlixoraGrey,
                modifier = Modifier.padding(horizontal = 18.dp)
            )
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(13.dp)
            ) {
                items(movies, key = { it.id }) { movie ->
                    MoviePoster(
                        movie = movie,
                        onClick = { onMovieClick(movie) }
                    )
                }
            }
        }
    }
}
