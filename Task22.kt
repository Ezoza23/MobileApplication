@HiltViewModel
class NoteDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: NoteRepository
) : ViewModel() {

    val noteId: Long = checkNotNull(savedStateHandle["noteId"])
}

composable("note/{noteId}") {
    val viewModel: NoteDetailViewModel = hiltViewModel()
    NoteDetailScreen(viewModel)
}
//SavedStateHandle reads the noteId navigation argument inside the ViewModel.
//
//The argument is restored after activity or process recreation when Android restores the saved navigation state.
//
//The JVM test confirms that SavedStateHandle provides the correct noteId to the ViewModel constructor.

