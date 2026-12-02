package uz.ttpu.notetakingapp

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import java.time.Instant
@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note): Long

    @Insert
    suspend fun insertAll(notes: List<Note>): List<Long>

    @Update
    suspend fun update(note: Note): Int

    @Delete
    suspend fun delete(note: Note): Int

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteById(id: Int): Int

    @Query("SELECT * FROM notes ORDER BY created_at DESC")
    fun getAll(): Flow<List<Note>>

    @Query("SELECT COUNT(*) FROM notes")
    suspend fun count(): Int

    @Query("SELECT * FROM notes WHERE created_at > :after ORDER BY created_at DESC")
    suspend fun getCreatedAfter(after: Instant): List<Note>

    @Query("SELECT * FROM notes WHERE title LIKE '%' || :q || '%' ORDER BY created_at DESC")
    fun search(q: String): Flow<List<Note>>

    @Query("UPDATE notes SET pinned = NOT pinned WHERE id = :id")
    suspend fun togglePin(id: Int): Int
}