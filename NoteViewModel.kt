package uz.ttpu.notetakingapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
class NoteViewModel(private val repo: NoteRepository) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _sortOrder = MutableStateFlow<SortOrder>(SortOrder.ByDate)
    val sortOrder: StateFlow<SortOrder> = _sortOrder.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    val notes: StateFlow<List<NoteUi>> =
        combine(
            _query
                .debounce(300)                          // Q14: wait until typing pauses
                .map { it.trim() }
                .distinctUntilChanged()
                .flatMapLatest { repo.observeNotes(it) },
            _sortOrder
        ) { notes, order -> notes.sortedBy(order).map { it.toUi() } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun onQueryChange(q: String) { _query.value = q }
    fun onSortChange(order: SortOrder) { _sortOrder.value = order }

    /** Returns true if the note was accepted, so the UI can clear the fields. */
    fun addNote(title: String, body: String): Boolean {
        val cleanTitle = title.trim()
        val problem = when {
            cleanTitle.isEmpty() -> "Title can't be empty"
            cleanTitle.length > MAX_TITLE_LENGTH -> "Title must be at most $MAX_TITLE_LENGTH characters"
            else -> null
        }
        _error.value = problem
        if (problem != null) return false

        viewModelScope.launch { repo.add(Note(title = cleanTitle, content = body.trim())) }
        return true
    }

    fun delete(id: Int) { viewModelScope.launch { repo.delete(id) } }
    fun togglePin(id: Int) { viewModelScope.launch { repo.togglePin(id) } }

    companion object {
        const val MAX_TITLE_LENGTH = 100

        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                NoteViewModel(RoomNoteRepositoryImpl(AppDatabase.getInstance(app).noteDao()))
            }
        }
    }
}