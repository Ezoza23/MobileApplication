package uz.ttpu.retrofit.presentation
import uz.ttpu.retrofit.data.User
sealed interface UserUiState {

    data object Loading : UserUiState

    data class Success(
        val users: List<User>
    ) : UserUiState

    data class Error(
        val message: String
    ) : UserUiState
}