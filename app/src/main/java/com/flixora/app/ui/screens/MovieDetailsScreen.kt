package com.flixora.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.flixora.app.data.Movie
import com.flixora.app.ui.theme.*

@Composable
fun MovieDetailsScreen(
    movie: Movie,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSave: () -> Unit,
    onPlay: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FlixoraBlack)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(470.dp)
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
                            listOf(
                                Color(0x44000000),
                                Color.Transparent,
                                FlixoraBlack
                            )
                        )
                    )
            )

            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(12.dp)
                    .background(
                        Color(0x99000000),
                        RoundedCornerShape(50)
                    )
            ) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            Text(
                "FLIXORA",
                color = FlixoraRed,
                fontSize = 21.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(20.dp)
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Text(
                movie.title,
                color = FlixoraWhite,
                fontSize = 30.sp,
                fontWeight = FontWeight.Black
            )

            Spacer(Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    movie.releaseYear.toString(),
                    color = FlixoraGrey,
                    fontSize = 13.sp
                )

                Text(
                    "⭐ ${movie.rating}",
                    color = Color(0xFFFFC107),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    movie.type.name,
                    color = FlixoraRed,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = onPlay,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = FlixoraRed
                ),
                shape = RoundedCornerShape(9.dp)
            ) {
                Icon(Icons.Default.PlayArrow, null)
                Spacer(Modifier.width(8.dp))
                Text(
                    "PLAY",
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = onSave,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(9.dp)
            ) {
                Icon(
                    if (isSaved) Icons.Default.Bookmark
                    else Icons.Default.BookmarkAdd,
                    contentDescription = null,
                    tint = FlixoraWhite
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    if (isSaved) "REMOVE FROM MY LIST"
                    else "ADD TO MY LIST",
                    color = FlixoraWhite
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "OVERVIEW",
                color = FlixoraRed,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                movie.description,
                color = FlixoraGrey,
                fontSize = 14.sp,
                lineHeight = 23.sp
            )

            Spacer(Modifier.height(25.dp))

            Text(
                "GENRES",
                color = FlixoraRed,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                movie.genres.forEach { genre ->
                    Surface(
                        color = FlixoraSurface,
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            genre,
                            color = FlixoraWhite,
                            fontSize = 11.sp,
                            modifier = Modifier.padding(
                                horizontal = 13.dp,
                                vertical = 8.dp
                            )
                        )
                    }
                }
            }

            Spacer(Modifier.height(35.dp))
        }
    }
}
