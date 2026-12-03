package uz.ttpu.retrofit.presentation


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import uz.ttpu.retrofit.data.User
import uz.ttpu.retrofit.data.GitHubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import uz.ttpu.retrofit.domain.ApiResult

class UserViewModel : ViewModel() {

    private val repository = GitHubRepository()

    private val _uiState =
        MutableStateFlow<UserUiState>(UserUiState.Loading)

    val uiState: StateFlow<UserUiState> = _uiState

    private val _selectedUser =
        MutableStateFlow<User?>(null)

    val selectedUser: StateFlow<User?> = _selectedUser

    private val _errorCode =
        MutableStateFlow<Int?>(null)

    val errorCode: StateFlow<Int?> = _errorCode

    private val _retryCount =
        MutableStateFlow(0)

    val retryCount: StateFlow<Int> = _retryCount

    fun load() {
        viewModelScope.launch {

            _uiState.value = UserUiState.Loading
            _errorCode.value = null

            when (val result = repository.getUsers()) {

                is ApiResult.Success -> {
                    _uiState.value =
                        UserUiState.Success(result.data)

                    _retryCount.value = 0
                }

                is ApiResult.NetworkError -> {
                    _uiState.value =
                        UserUiState.Error("No network")
                }

                is ApiResult.HttpError -> {
                    _errorCode.value = result.code

                    _uiState.value =
                        UserUiState.Error(
                            "Server error: ${result.code}"
                        )
                }

                is ApiResult.UnknownError -> {
                    _uiState.value =
                        UserUiState.Error(result.message)
                }
            }
        }
    }

    fun retry() {
        viewModelScope.launch {

            _uiState.value = UserUiState.Loading

            when (val result = repository.getUsers()) {

                is ApiResult.Success -> {
                    _uiState.value =
                        UserUiState.Success(result.data)

                    _retryCount.value = 0
                }

                is ApiResult.NetworkError -> {
                    _retryCount.value++

                    _uiState.value =
                        UserUiState.Error("No network")
                }

                is ApiResult.HttpError -> {
                    _errorCode.value = result.code

                    _uiState.value =
                        UserUiState.Error(
                            "Server error: ${result.code}"
                        )
                }

                is ApiResult.UnknownError -> {
                    _uiState.value =
                        UserUiState.Error(result.message)
                }
            }
        }
    }

    fun loadUser(login: String) {
        viewModelScope.launch {

            when (val result = repository.getUser(login)) {

                is ApiResult.Success -> {
                    _selectedUser.value = result.data
                }

                is ApiResult.HttpError -> {
                    _errorCode.value = result.code
                }

                else -> {
                    _selectedUser.value = null
                }
            }
        }
    }

    fun test404() {
        loadUser("no-such-login-xyz")
    }
}