package uz.ttpu.composearchlab.ui.theme.signin

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TastePickerViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        TastePickerState(artists = seedArtists)
    )

    val state: StateFlow<TastePickerState> = _state.asStateFlow()

    fun onGenreClick(genre: String) {
        _state.update { currentState ->

            if (currentState.selectedGenre == genre) {
                currentState.copy(selectedGenre = null)
            } else {
                currentState.copy(selectedGenre = genre)
            }
        }
    }

    fun onArtistLikeToggled(id: Int) {
        _state.update { currentState ->

            if (id in currentState.likedIds) {
                currentState.copy(
                    likedIds = currentState.likedIds - id
                )
            } else {
                currentState.copy(
                    likedIds = currentState.likedIds + id
                )
            }
        }
    }
}
