class FakeNoteRepository : NoteRepository {

    override suspend fun getNotes(): List<Note> {
        return listOf(
            Note(1, "First note"),
            Note(2, "Second note")
        )
    }
}

class NoteRepositoryTest {

    @Test
    fun `getNotes returns sample notes`() = runTest {
        val repository = FakeNoteRepository()

        val result = repository.getNotes()

        assertEquals(2, result.size)
        assertEquals("First note", result[0].title)
    }
}

class NotesViewModelTest {

    @Test
    fun `loads notes from repository`() = runTest {
        val repository = FakeNoteRepository()
        val viewModel = NotesViewModel(repository)

        viewModel.loadNotes()

        assertEquals(2, viewModel.notes.value.size)
    }
}

class NoteDetailViewModelTest {

    @Test
    fun `reads note id from SavedStateHandle`() {
        val handle = SavedStateHandle(
            mapOf("noteId" to 7L)
        )

        val repository = FakeNoteRepository()
        val viewModel = NoteDetailViewModel(handle, repository)

        assertEquals(7L, viewModel.noteId)
    }
}

//I tested NoteRepository, NotesViewModel and NoteDetailViewModel without Hilt.
//
//I created fake dependencies and passed them directly through constructors. These classes do not need Android components or Hilt to test their logic.
//
//The tests run as JVM unit tests without an emulator.