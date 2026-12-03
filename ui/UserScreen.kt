package uz.ttpu.retrofit.presentation




import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel



@Composable
fun UserScreen(
    vm: UserViewModel = viewModel()
) {

    val uiState by vm.uiState.collectAsState()
    val selectedUser by vm.selectedUser.collectAsState()
    val retryCount by vm.retryCount.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        vm.load()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "GitHub Users",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = uiState) {

            is UserUiState.Loading -> {

                CircularProgressIndicator()
            }

            is UserUiState.Success -> {

                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {

                    items(
                        items = state.users,
                        key = { user -> user.id }
                    ) { user ->

                        Text(
                            text = user.login,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    vm.loadUser(user.login)
                                }
                                .padding(12.dp)
                        )
                    }
                }
            }

            is UserUiState.Error -> {

                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (retryCount < 3) {

                    Button(
                        onClick = { vm.retry() }
                    ) {
                        Text("Retry")
                    }

                } else {

                    Button(
                        onClick = {
                            context.startActivity(
                                Intent(Settings.ACTION_WIFI_SETTINGS)
                            )
                        }
                    ) {
                        Text("Open Wi-Fi settings")
                    }
                }
            }
        }

        selectedUser?.let { user ->

            Divider()

            Text("Selected User")
            Text("Login: ${user.login}")
            Text("ID: ${user.id}")
            Text("Avatar URL: ${user.avatarUrl}")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { vm.test404() }
        ) {
            Text("Test 404 error")
        }
    }
}
