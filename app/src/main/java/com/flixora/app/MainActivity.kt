package com.flixora.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flixora.app.data.ContentType
import com.flixora.app.data.Movie
import com.flixora.app.data.MovieRepository
import com.flixora.app.navigation.AppTab
import com.flixora.app.ui.components.MoviePoster
import com.flixora.app.ui.screens.HomeScreen
import com.flixora.app.ui.screens.MovieDetailsScreen
import com.flixora.app.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FlixoraTheme {
                FlixoraApp()
            }
        }
    }
}

@Composable
fun FlixoraApp() {
    var currentTab by remember { mutableStateOf(AppTab.HOME) }
    var selectedMovie by remember { mutableStateOf<Movie?>(null) }

    val myList = remember { mutableStateListOf<String>() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = FlixoraBlack
    ) {
        if (selectedMovie != null) {
            MovieDetailsScreen(
                movie = selectedMovie!!,
                isSaved = myList.contains(selectedMovie!!.id),
                onBack = { selectedMovie = null },
                onSave = {
                    val id = selectedMovie!!.id
                    if (myList.contains(id)) {
                        myList.remove(id)
                    } else {
                        myList.add(id)
                    }
                },
                onPlay = {
                    // A legal playback source and player will be connected later.
                }
            )
        } else {
            Scaffold(
                containerColor = FlixoraBlack,
                bottomBar = {
                    FlixoraBottomNavigation(
                        currentTab = currentTab,
                        onTabSelected = { currentTab = it }
                    )
                }
            ) { padding ->
                when (currentTab) {
                    AppTab.HOME -> {
                        HomeScreen(
                            onMovieClick = { selectedMovie = it },
                            modifier = Modifier.padding(padding)
                        )
                    }

                    AppTab.MOVIES -> {
                        CatalogScreen(
                            title = "MOVIES",
                            movies = MovieRepository.getMovies(),
                            onMovieClick = { selectedMovie = it },
                            modifier = Modifier.padding(padding)
                        )
                    }

                    AppTab.SERIES -> {
                        CatalogScreen(
                            title = "TV SERIES",
                            movies = MovieRepository.getSeries(),
                            onMovieClick = { selectedMovie = it },
                            modifier = Modifier.padding(padding),
                            emptyMessage = "TV Series catalog is coming soon."
                        )
                    }

                    AppTab.MY_LIST -> {
                        CatalogScreen(
                            title = "MY LIST",
                            movies = MovieRepository.getAll().filter {
                                myList.contains(it.id)
                            },
                            onMovieClick = { selectedMovie = it },
                            modifier = Modifier.padding(padding),
                            emptyMessage = "Your watchlist is empty. Add movies to get started."
                        )
                    }

                    AppTab.PROFILE -> {
                        ProfileScreen(
                            modifier = Modifier.padding(padding)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FlixoraBottomNavigation(
    currentTab: AppTab,
    onTabSelected: (AppTab) -> Unit
) {
    val tabs = listOf(
        AppTab.HOME to Icons.Default.Home,
        AppTab.MOVIES to Icons.Default.Movie,
        AppTab.SERIES to Icons.Default.Tv,
        AppTab.MY_LIST to Icons.Default.Bookmark,
        AppTab.PROFILE to Icons.Default.Person
    )

    NavigationBar(
        containerColor = Color(0xFF101010),
        contentColor = Color.White
    ) {
        tabs.forEach { (tab, icon) ->
            NavigationBarItem(
                selected = currentTab == tab,
                onClick = { onTabSelected(tab) },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = tab.title
                    )
                },
                label = {
                    Text(tab.title, fontSize = 9.sp)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = FlixoraRed,
                    selectedTextColor = FlixoraRed,
                    indicatorColor = Color(0xFF301316),
                    unselectedIconColor = FlixoraGrey,
                    unselectedTextColor = FlixoraGrey
                )
            )
        }
    }
}

@Composable
fun CatalogScreen(
    title: String,
    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit,
    modifier: Modifier = Modifier,
    emptyMessage: String = "No movies available."
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FlixoraBlack)
    ) {
        Text(
            title,
            color = FlixoraWhite,
            fontSize = 25.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(
                start = 20.dp,
                top = 22.dp,
                bottom = 20.dp
            )
        )

        if (movies.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    emptyMessage,
                    color = FlixoraGrey,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(
                    start = 18.dp,
                    end = 18.dp,
                    bottom = 25.dp
                ),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                items(movies.chunked(2)) { rowMovies ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        rowMovies.forEach { movie ->
                            MoviePoster(
                                movie = movie,
                                onClick = { onMovieClick(movie) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(FlixoraBlack)
            .padding(22.dp)
    ) {
        Text(
            "MY PROFILE",
            color = FlixoraWhite,
            fontSize = 26.sp,
            fontWeight = FontWeight.Black
        )

        Spacer(Modifier.height(28.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = null,
                tint = FlixoraRed,
                modifier = Modifier.size(65.dp)
            )

            Spacer(Modifier.width(15.dp))

            Column {
                Text(
                    "FLIXORA USER",
                    color = FlixoraWhite,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Guest Account",
                    color = FlixoraGrey,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(Modifier.height(30.dp))
        HorizontalDivider(color = FlixoraSurface)

        ProfileOption(Icons.Default.Settings, "Settings")
        ProfileOption(Icons.Default.Language, "Language")
        ProfileOption(Icons.Default.DarkMode, "Appearance")
        ProfileOption(Icons.Default.Info, "About FLIXORA")

        Spacer(Modifier.weight(1f))

        Text(
            "FLIXORA  •  VERSION 1.0",
            color = FlixoraMuted,
            fontSize = 10.sp,
            letterSpacing = 2.sp
        )
    }
}

@Composable
fun ProfileOption(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = FlixoraRed
        )

        Spacer(Modifier.width(15.dp))

        Text(
            title,
            color = FlixoraWhite,
            fontSize = 14.sp
        )

        Spacer(Modifier.weight(1f))

        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = FlixoraGrey
        )
    }
}
