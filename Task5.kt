package uz.ttpu.composearchlab.ui.theme.signin

sealed interface SignInUiState{
    data object SignIn: SignInUiState
    data object InProgress: SignInUiState
    data class Error(val errorMessage: String): SignInUiState
    data class SignedIn(val email: String): SignInUiState

}
// A sealed interface is better than an enum because
// different states can carry different data.
// Error stores an error message, and SignedIn stores an email.
// An enum would require additional properties or external data
// to represent this information.
