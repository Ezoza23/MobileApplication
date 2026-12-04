@HiltViewModel
class DraftViewModel @Inject constructor() : ViewModel() {

    var draftTitle by mutableStateOf("")
        private set

    var draftBody by mutableStateOf("")
        private set

    fun updateTitle(value: String) {
        draftTitle = value
    }

    fun updateBody(value: String) {
        draftBody = value
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("DraftViewModel", "ViewModel cleared")
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            Button(onClick = {
                navController.navigate("edit")
            }) {
                Text("Edit draft")
            }
        }

        navigation(
            route = "edit",
            startDestination = "editTitle"
        ) {
            composable("editTitle") { backStackEntry ->

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("edit")
                }

                val viewModel: DraftViewModel =
                    hiltViewModel(parentEntry)

                EditTitleScreen(
                    viewModel = viewModel,
                    onNext = {
                        navController.navigate("editBody")
                    }
                )
            }

            composable("editBody") { backStackEntry ->

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry("edit")
                }

                val viewModel: DraftViewModel =
                    hiltViewModel(parentEntry)

                EditBodyScreen(viewModel)
            }
        }
    }
}

@Composable
fun EditTitleScreen(
    viewModel: DraftViewModel,
    onNext: () -> Unit
) {
    Column {
        TextField(
            value = viewModel.draftTitle,
            onValueChange = { viewModel.updateTitle(it) },
            label = { Text("Enter title") }
        )

        Button(onClick = onNext) {
            Text("Next")
        }
    }
}

@Composable
fun EditBodyScreen(viewModel: DraftViewModel) {

    Column {
        Text("Draft title: ${viewModel.draftTitle}")

        TextField(
            value = viewModel.draftBody,
            onValueChange = { viewModel.updateBody(it) },
            label = { Text("Enter body") }
        )
    }
}

//Both screens use the same DraftViewModel by requesting it from the parent edit navigation graph.
//
//The draft is shared between the two screens. When the edit graph is removed from the back stack, its ViewModel is cleared and onCleared() is called.