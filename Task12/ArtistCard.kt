package uz.ttpu.composearchlab.ui.theme.signin


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ArtistCard(
    artist: Artist,
    liked: Boolean,
    onLikeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(88.dp)
                .background(
                    color = Color.hsv(
                        (artist.id * 47 % 360).toFloat(),
                        0.5f,
                        0.8f
                    ),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = artist.name.first().toString(),
                color = Color.White
            )
        }

        Text(
            text = artist.name,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )

        IconButton(
            onClick = onLikeClick
        ) {
            Icon(
                imageVector = if (liked) {
                    Icons.Default.Favorite
                } else {
                    Icons.Default.FavoriteBorder
                },
                contentDescription = if (liked) {
                    "Unlike ${artist.name}"
                } else {
                    "Like ${artist.name}"
                }
            )
        }
    }
}
@Preview(showBackground = true, name = "Liked Artist")
@Composable
fun ArtistCardLikedPreview() {
    ArtistCard(
        artist = seedArtists[0],
        liked = true,
        onLikeClick = {}
    )
}

@Preview(showBackground = true, name = "Not Liked Artist")
@Composable
fun ArtistCardNotLikedPreview() {
    ArtistCard(
        artist = seedArtists[0],
        liked = false,
        onLikeClick = {}
    )
}
