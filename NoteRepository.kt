package uz.ttpu.notetakingapp

import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun observeNotes(query: String): Flow<List<Note>>
    suspend fun add(note: Note)
    suspend fun delete(id: Int)
    suspend fun togglePin(id: Int)
}

class RoomNoteRepositoryImpl(private val dao: NoteDao) : NoteRepository {
    override fun observeNotes(query: String): Flow<List<Note>> =
        if (query.isBlank()) dao.getAll() else dao.search(query)

    override suspend fun add(note: Note) { dao.insert(note) }
    override suspend fun delete(id: Int) { dao.deleteById(id) }
    override suspend fun togglePin(id: Int) { dao.togglePin(id) }
}