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

        // TODO 1: Double-tap protection
        if (_uiState.value is SignInUiState.InProgress) {
            return
        }
        // TODO 2: Update state before starting the coroutine
        _uiState.value = SignInUiState.InProgress
        // TODO 3: Start a coroutine
        viewModelScope.launch {
            delay(1500)

            // TODO 4: Check password
            if (password == "kotlin123") {
                _uiState.value = SignInUiState.SignedIn(email)
            } else {
                _uiState.value =
                    SignInUiState.Error("Wrong email or password")
            }
        }
}
}
// _uiState is private and mutable because only the ViewModel
// should be allowed to change the UI state.
// uiState is exposed as read-only State so Composables can
// observe changes without modifying the state themselves.
