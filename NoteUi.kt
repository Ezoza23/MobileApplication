package uz.ttpu.notetakingapp

import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class NoteUi(
    val id: Int,
    val title: String,
    val preview: String,
    val dateText: String,
    val pinned: Boolean
)

sealed interface SortOrder {
    data object ByDate : SortOrder
    data object ByTitle : SortOrder
    data object PinnedFirst : SortOrder
}

private val dateFormatter =
    DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm").withZone(ZoneId.systemDefault())

fun Note.toUi() = NoteUi(
    id = id,
    title = title,
    preview = content,
    dateText = dateFormatter.format(createdAt),
    pinned = pinned
)

fun List<Note>.sortedBy(order: SortOrder): List<Note> = when (order) {
    SortOrder.ByDate -> sortedByDescending { it.createdAt }
    SortOrder.ByTitle -> sortedWith(
        compareBy(String.CASE_INSENSITIVE_ORDER) { it: Note -> it.title }
            .thenByDescending { it.createdAt }      // same title → newest first
    )
    SortOrder.PinnedFirst -> sortedWith(
        compareByDescending<Note> { it.pinned }.thenByDescending { it.createdAt }
    )
}