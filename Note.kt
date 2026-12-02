package uz.ttpu.notetakingapp

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import androidx.room.Index
import java.time.Instant
@Entity(tableName = "notes", indices = [Index("created_at")])
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    @ColumnInfo(name = "created_at") val createdAt: Instant = Instant.now(),
    val pinned: Boolean = false,
     @ColumnInfo(defaultValue = "NORMAL") val priority: Priority = Priority.NORMAL
) {
    @Ignore var isSelected: Boolean = false
}