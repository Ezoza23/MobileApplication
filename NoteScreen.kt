package uz.ttpu.notetakingapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.foundation.clickable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun NoteScreen(vm: NoteViewModel, modifier: Modifier = Modifier) {
    val notes by vm.notes.collectAsStateWithLifecycle()
    val query by vm.query.collectAsStateWithLifecycle()
    val sortOrder by vm.sortOrder.collectAsStateWithLifecycle()
    val error by vm.error.collectAsStateWithLifecycle()

    var title by rememberSaveable { mutableStateOf("") }
    var body by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(start = 16.dp, top = 16.dp, end = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = vm::onQueryChange,
            label = { Text("Search by title") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(
                SortOrder.ByDate to "Date",
                SortOrder.ByTitle to "Title",
                SortOrder.PinnedFirst to "Pinned"
            ).forEach { (order, label) ->
                FilterChip(
                    selected = sortOrder == order,
                    onClick = { vm.onSortChange(order) },
                    label = { Text(label) }
                )
            }
        }

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            singleLine = true,
            isError = error != null,
            supportingText = { error?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = body,
            onValueChange = { body = it },
            label = { Text("Note") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { if (vm.addNote(title, body)) { title = ""; body = "" } },
            modifier = Modifier.align(Alignment.End)
        ) { Text("Add") }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(
                bottom = 16.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
        )) {
            items(notes, key = { it.id }) { note ->
                NoteCard(
                    note = note,
                    onTogglePin = { vm.togglePin(note.id) },
                    onDelete = { vm.delete(note.id) }
                )
            }
        }
    }
}

@Composable
private fun NoteCard(note: NoteUi, onTogglePin: () -> Unit, onDelete: () -> Unit) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    Card(modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded }) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = (if (note.pinned) "📌 " else "") + note.title, style = MaterialTheme.typography.titleMedium)
                if (note.preview.isNotBlank()) {
                    Text(
                        note.preview,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = if (expanded) Int.MAX_VALUE else 2
                    )
                }
                Text(note.dateText, style = MaterialTheme.typography.labelSmall)
            }
            TextButton(onClick = onTogglePin) { Text(text = if (note.pinned) "Unpin" else "Pin") }
            TextButton(onClick = onDelete) { Text(text = "Delete") }
        }
    }
}