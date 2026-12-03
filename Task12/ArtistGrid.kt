package uz.ttpu.composearchlab.ui.theme.signin

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ArtistGrid(
    artists: List<Artist>,
    likedIds: Set<Int>,
    onLikeClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier,
        contentPadding = PaddingValues(8.dp)
    ) {
        items(
            items = artists,
            key = { artist -> artist.id }
        ) { artist ->

            ArtistCard(
                artist = artist,
                liked = artist.id in likedIds,
                onLikeClick = {
                    onLikeClick(artist.id)
                }
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ArtistGridPreview() {
    ArtistGrid(
        artists = seedArtists,
        likedIds = setOf(1, 4, 7),
        onLikeClick = {}
    )
}
