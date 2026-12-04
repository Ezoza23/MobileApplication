interface NoteRepository {
    suspend fun getNotes(): List<Note>
}

class RoomNoteRepository @Inject constructor(
    private val dao: NoteDao
) : NoteRepository {

    override suspend fun getNotes(): List<Note> {
        return dao.getAllNotes()
    }
}

class FakeNoteRepository @Inject constructor() : NoteRepository {

    override suspend fun getNotes(): List<Note> {
        return listOf(
            Note(id = 1, title = "First sample note"),
            Note(id = 2, title = "Second sample note"),
            Note(id = 3, title = "Third sample note")
        )
    }
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindNoteRepository(
        repository: RoomNoteRepository
    ): NoteRepository
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    companion object {
        @Provides
        fun provideNoteRepository(
            roomRepository: RoomNoteRepository,
            fakeRepository: FakeNoteRepository
        ): NoteRepository {
            return if (BuildConfig.USE_FAKE_DATA) {
                fakeRepository
            } else {
                roomRepository
            }
        }
    }
}

//NoteRepository is an interface with two implementations: RoomNoteRepository and FakeNoteRepository.
//
//RoomNoteRepository loads notes from the Room database. FakeNoteRepository returns sample notes for testing.
//
//The debug switch selects which implementation the app uses. This allows testing the UI without depending on the real database.