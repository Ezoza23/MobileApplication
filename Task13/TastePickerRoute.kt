package uz.ttpu.composearchlab.ui.theme.signin


import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TastePickerRoute(
    viewModel: TastePickerViewModel = viewModel()
) {
    val state = viewModel.state.collectAsStateWithLifecycle().value

    TastePickerScreen(
        state = state,
        onGenreClick = viewModel::onGenreClick,
        onLikeClick = viewModel::onArtistLikeToggled
    )
}
