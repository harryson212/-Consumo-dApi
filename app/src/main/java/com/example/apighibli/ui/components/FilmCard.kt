package com.example.apighibli.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.apighibli.domain.model.Film
import com.example.apighibli.R // Asegúrate de importar tus recursos si usas un placeholder local

@Composable
fun FilmCard(
    film: Film,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(film.image)
                    .crossfade(true)
                    .build(),
                contentDescription = film.title,

                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(100.dp)
                    .height(150.dp),
                placeholder = painterResource(id = android.R.drawable.ic_menu_gallery),
                error = painterResource(id = android.R.drawable.ic_menu_report_image)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = film.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))


                Text(
                    text = "Título original: ${film.originalTitle}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Director: ${film.director}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Estreno: ${film.releaseDate}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Duración: ${film.runningTime} min",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "⭐ Rotten Tomatoes: ${film.rtScore}%",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}


@Preview(showBackground = true, widthDp = 360)
@Composable
fun FilmCardPreview() {
    MaterialTheme {
        FilmCard(
            film = Film(
                id = "2baf70d1-42bb-4437-b551-e5fed5a87abe",
                title = "Castle in the Sky",
                originalTitle = "Tenkū no shiro Rapyuta",
                description = "",
                director = "Hayao Miyazaki",
                releaseDate = "1986",
                runningTime = "124",
                rtScore = "95",
                image = "https://image.tmdb.org/t/p/w500/npOnzAbLh6VOIu3naU5QaC1WoXR.jpg"
            )
        )
    }
}