package uz.ttpu.composearchlab.ui.theme.signin
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
@Composable
fun SignInScreen(
    uiState: SignInUiState,
    onSignIn: (email: String, password: String) -> Unit,
    modifier: Modifier = Modifier
) {

    var email by rememberSaveable {
        mutableStateOf("")
    }

    var password by rememberSaveable {
        mutableStateOf("")
    }

    when (uiState) {

        is SignInUiState.SignedOut -> {
            SignInForm(
                email = email,
                password = password,
                onEmailChange = { email = it },
                onPasswordChange = { password = it },
                onSignIn = onSignIn,
                enabled = true,
                modifier = modifier
            )
        }

        is SignInUiState.InProgress -> {
            Column(modifier = modifier) {

                SignInForm(
                    email = email,
                    password = password,
                    onEmailChange = { email = it },
                    onPasswordChange = { password = it },
                    onSignIn = onSignIn,
                    enabled = false
                )

                CircularProgressIndicator()
            }
        }

        is SignInUiState.SignedIn -> {
            Text(
                text = "Welcome, ${uiState.email}",
                modifier = modifier
            )
        }

        is SignInUiState.Error -> {
            SignInForm(
                email = email,
                password = password,
                onEmailChange = { email = it },
                onPasswordChange = { password = it },
                onSignIn = onSignIn,
                enabled = true,
                modifier = modifier
            )
        }
    }
}
@Composable
private fun SignInForm(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignIn: (String, String) -> Unit,
    enabled: Boolean,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = email,
            onValueChange = onEmailChange,
            label = { Text("Email") },
            enabled = enabled,
            singleLine = true
        )

        OutlinedTextField(
            value = password,
            onValueChange = onPasswordChange,
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            enabled = enabled,
            singleLine = true
        )

        Button(
            onClick = {
                onSignIn(email, password)
            },
            enabled = enabled
        ) {
            Text("Sign in")
        }
    }
}
@Composable
fun SignInRoute() {

    val viewModel: SignInViewModel = viewModel()

    val uiState = viewModel.uiState.value

    // Create Snackbar state
    val snackbarHostState = remember {
        SnackbarHostState()
    }

    // Observe UI state and show Snackbar on Error
    LaunchedEffect(uiState) {
        if (uiState is SignInUiState.Error) {
            snackbarHostState.showSnackbar(uiState.message)
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        }
    ) { innerPadding ->

        SignInScreen(
            uiState = uiState,
            onSignIn = viewModel::onSignIn,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
// After rotation, the same Snackbar appears again because
// the ViewModel survives configuration changes and still holds
// the Error state. The old composition is destroyed and a new
// composition is created, so LaunchedEffect runs again.
