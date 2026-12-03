package uz.ttpu.composearchlab.ui.theme.signin
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SignInViewModel: ViewModel() {
    private val _uiState =
        mutableStateOf<SignInUiState>(SignInUiState.SignedOut)

    val uiState: State<SignInUiState>
        get() = _uiState

    fun onSignIn(email: String, password: String) {

        // Ignore duplicate calls
        if (_uiState.value is SignInUiState.InProgress) {
            return
        }

        // Mark sign-in as running
        _uiState.value = SignInUiState.InProgress

        viewModelScope.launch {
            delay(1500)

            if (password == "kotlin123") {
                _uiState.value = SignInUiState.SignedIn(email)
            } else {
                _uiState.value =
                    SignInUiState.Error("Wrong email or password")
            }
        }
    }

    fun onErrorShown() {
        if (_uiState.value is SignInUiState.Error) {
            _uiState.value = SignInUiState.SignedOut
        }
    }
}
// _uiState is private and mutable because only the ViewModel
// should be allowed to change the UI state.
// uiState is exposed as read-only State so Composables can
// observe changes without modifying the state themselves.
