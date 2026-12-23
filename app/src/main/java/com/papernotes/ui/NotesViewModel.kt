package com.papernotes.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.papernotes.PaperNotesApplication
import com.papernotes.data.Note
import com.papernotes.data.NoteCollection
import com.papernotes.data.NoteContent
import com.papernotes.data.NoteSort
import com.papernotes.data.NotesData
import com.papernotes.data.NotesLogic
import com.papernotes.ui.i18n.NotesMessage
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class NotesUiState(
    val data: NotesData = NotesData(),
    val collection: NoteCollection = NoteCollection.All,
    val query: String = "",
    val sort: NoteSort = NoteSort.Updated,
    val selectedNoteId: String? = null,
) {
    val visibleNotes: List<Note>
        get() = NotesLogic.visibleNotes(data, collection, query, sort)

    val selectedNote: Note?
        get() = data.notes.firstOrNull { it.id == selectedNoteId }

    val isSearching: Boolean
        get() = query.isNotBlank()

    val onboardingVisible: Boolean
        get() = !data.onboardingSeen
}

sealed interface NotesEvent {
    data class Message(
        val message: NotesMessage,
        val actionLabel: NotesMessage? = null,
        val action: (() -> Unit)? = null,
    ) : NotesEvent
}

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as PaperNotesApplication).repository

    private val _uiState = MutableStateFlow(NotesUiState(data = repository.data.value))
    val uiState = _uiState.asStateFlow()

    private val _events = Channel<NotesEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    /** Notes created in this session are discarded on close when left blank. */
    private val draftNoteIds = mutableSetOf<String>()

    init {
        viewModelScope.launch {
            repository.data.collect { data ->
                _uiState.update { state ->
                    val selectedStillExists =
                        state.selectedNoteId != null && data.notes.any { it.id == state.selectedNoteId }
                    state.copy(
                        data = data,
                        selectedNoteId = state.selectedNoteId.takeIf { selectedStillExists },
                    )
                }
            }
        }
    }

    fun selectCollection(collection: NoteCollection) {
        _uiState.update { state ->
            val keepSelection = state.selectedNoteId?.let { id ->
                NotesLogic.notesFor(state.data, collection).any { it.id == id }
            } == true
            state.copy(
                collection = collection,
                query = "",
                selectedNoteId = state.selectedNoteId.takeIf { keepSelection },
            )
        }
    }

    fun selectNote(noteId: String) {
        val previous = _uiState.value.selectedNoteId
        if (previous != null && previous != noteId) discardDraftIfEmpty(previous)
        _uiState.update { it.copy(selectedNoteId = noteId) }
    }

    fun closeNote() {
        discardDraftIfEmpty(_uiState.value.selectedNoteId)
        _uiState.update { it.copy(selectedNoteId = null) }
    }

    fun setQuery(query: String) {
        _uiState.update { it.copy(query = query) }
    }

    fun clearSearch() {
        _uiState.update { it.copy(query = "") }
    }

    fun setSort(sort: NoteSort) {
        _uiState.update { it.copy(sort = sort) }
    }

    fun addNote() {
        val state = _uiState.value
        val folderId = (state.collection as? NoteCollection.InFolder)?.folderId
        val note = NotesLogic.createNote(folderId)
        draftNoteIds += note.id
        viewModelScope.launch {
            repository.mutate { data -> data.copy(notes = data.notes + note) }
            _uiState.update { current ->
                current.copy(
                    collection = if (current.collection == NoteCollection.Archive ||
                        current.collection == NoteCollection.Trash
                    ) {
                        NoteCollection.All
                    } else {
                        current.collection
                    },
                    query = "",
                    selectedNoteId = note.id,
                )
            }
        }
    }

    fun saveNote(id: String, content: NoteContent) {
        val cleaned = content.cleaned()
        if (cleaned.hasContent) draftNoteIds.remove(id)
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map { note ->
                        if (note.id != id) {
                            note
                        } else if (note.toContent().cleaned() == cleaned) {
                            note
                        } else {
                            note.copy(
                                title = cleaned.title,
                                body = cleaned.body,
                                checklist = cleaned.checklist,
                                bullets = cleaned.bullets,
                                numbered = cleaned.numbered,
                                tableRows = cleaned.tableRows,
                                updatedAt = now,
                            )
                        }
                    },
                )
            }
        }
    }

    fun setPinned(id: String, pinned: Boolean) {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == id) it.copy(isPinned = pinned, updatedAt = now) else it
                    },
                )
            }
        }
    }

    fun archive(id: String) {
        val note = findNote(id) ?: return
        if (note.isTrashed) return
        val wasSelected = _uiState.value.selectedNoteId == id
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == id) {
                            it.copy(isArchived = true, isPinned = false, updatedAt = now)
                        } else {
                            it
                        }
                    },
                )
            }
        }
        if (wasSelected && _uiState.value.collection != NoteCollection.Archive) {
            _uiState.update { it.copy(selectedNoteId = null) }
        }
        send(
            NotesEvent.Message(NotesMessage.NoteArchived, NotesMessage.Undo) {
                viewModelScope.launch {
                    repository.mutate { data ->
                        data.copy(
                            notes = data.notes.map {
                                if (it.id == id) {
                                    it.copy(
                                        isArchived = note.isArchived,
                                        isPinned = note.isPinned,
                                        updatedAt = note.updatedAt,
                                    )
                                } else {
                                    it
                                }
                            },
                        )
                    }
                    if (wasSelected) _uiState.update { it.copy(selectedNoteId = id) }
                }
            },
        )
    }

    fun unarchive(id: String) {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == id) it.copy(isArchived = false, updatedAt = now) else it
                    },
                )
            }
        }
        if (_uiState.value.collection == NoteCollection.Archive) {
            _uiState.update { it.copy(selectedNoteId = null) }
        }
        send(NotesEvent.Message(NotesMessage.NoteUnarchived))
    }

    fun moveToTrash(id: String) {
        val note = findNote(id) ?: return
        if (note.isTrashed) return
        val wasSelected = _uiState.value.selectedNoteId == id
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == id) {
                            it.copy(
                                isTrashed = true,
                                trashedAt = now,
                                isArchived = false,
                                isPinned = false,
                            )
                        } else {
                            it
                        }
                    },
                )
            }
        }
        if (wasSelected) _uiState.update { it.copy(selectedNoteId = null) }
        send(
            NotesEvent.Message(NotesMessage.NoteTrashed, NotesMessage.Undo) {
                viewModelScope.launch {
                    repository.mutate { data ->
                        data.copy(
                            notes = data.notes.map {
                                if (it.id == id) {
                                    it.copy(
                                        isTrashed = note.isTrashed,
                                        trashedAt = note.trashedAt,
                                        isArchived = note.isArchived,
                                        isPinned = note.isPinned,
                                    )
                                } else {
                                    it
                                }
                            },
                        )
                    }
                    if (wasSelected) _uiState.update { it.copy(selectedNoteId = id) }
                }
            },
        )
    }

    fun restoreFromTrash(id: String) {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == id) {
                            it.copy(isTrashed = false, trashedAt = null, updatedAt = now)
                        } else {
                            it
                        }
                    },
                )
            }
        }
        if (_uiState.value.collection == NoteCollection.Trash) {
            _uiState.update { it.copy(selectedNoteId = null) }
        }
        send(NotesEvent.Message(NotesMessage.NoteRestored))
    }

    fun deleteForever(id: String) {
        val note = findNote(id) ?: return
        val wasSelected = _uiState.value.selectedNoteId == id
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(notes = data.notes.filterNot { it.id == id })
            }
        }
        if (wasSelected) _uiState.update { it.copy(selectedNoteId = null) }
        send(
            NotesEvent.Message(NotesMessage.NoteDeleted, NotesMessage.Undo) {
                viewModelScope.launch {
                    repository.mutate { data ->
                        data.copy(notes = data.notes.filterNot { it.id == note.id } + note)
                    }
                    if (wasSelected) _uiState.update { it.copy(selectedNoteId = note.id) }
                }
            },
        )
    }

    fun emptyTrash() {
        val removed = _uiState.value.data.notes.filter { it.isTrashed }
        if (removed.isEmpty()) return
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(notes = data.notes.filterNot { it.isTrashed })
            }
        }
        _uiState.update { it.copy(selectedNoteId = null) }
        send(
            NotesEvent.Message(NotesMessage.TrashEmptied, NotesMessage.Undo) {
                viewModelScope.launch {
                    repository.mutate { data ->
                        data.copy(notes = data.notes.filterNot { note ->
                            removed.any { it.id == note.id }
                        } + removed)
                    }
                }
            },
        )
    }

    fun moveToFolder(noteId: String, folderId: String?) {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    notes = data.notes.map {
                        if (it.id == noteId) it.copy(folderId = folderId, updatedAt = now) else it
                    },
                )
            }
        }
        val name = folderId?.let { _uiState.value.data.folderName(it) }
        send(NotesEvent.Message(NotesMessage.MovedTo(name)))
    }

    fun createFolder(name: String): Boolean {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return false
        if (_uiState.value.data.folders.any { it.name.equals(trimmed, ignoreCase = true) }) {
            send(NotesEvent.Message(NotesMessage.FolderExists(trimmed)))
            return false
        }
        val folder = NotesLogic.createFolder(trimmed)
        viewModelScope.launch {
            repository.mutate { data -> data.copy(folders = data.folders + folder) }
            _uiState.update {
                it.copy(collection = NoteCollection.InFolder(folder.id), selectedNoteId = null)
            }
        }
        send(NotesEvent.Message(NotesMessage.FolderCreated))
        return true
    }

    fun renameFolder(folderId: String, name: String): Boolean {
        val trimmed = name.trim()
        if (trimmed.isEmpty()) return false
        if (_uiState.value.data.folders.any {
                it.id != folderId && it.name.equals(trimmed, ignoreCase = true)
            }
        ) {
            send(NotesEvent.Message(NotesMessage.FolderExists(trimmed)))
            return false
        }
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    folders = data.folders.map {
                        if (it.id == folderId) it.copy(name = trimmed) else it
                    },
                )
            }
        }
        return true
    }

    fun deleteFolder(folderId: String) {
        val folder = _uiState.value.data.folders.firstOrNull { it.id == folderId } ?: return
        val affected = _uiState.value.data.notes.filter { it.folderId == folderId }
        viewModelScope.launch {
            repository.mutate { data ->
                data.copy(
                    folders = data.folders.filterNot { it.id == folderId },
                    notes = data.notes.map {
                        if (it.folderId == folderId) it.copy(folderId = null) else it
                    },
                )
            }
            _uiState.update {
                if (it.collection == NoteCollection.InFolder(folderId)) {
                    it.copy(collection = NoteCollection.All, selectedNoteId = null)
                } else {
                    it
                }
            }
        }
        val undo: (() -> Unit)? = if (affected.isEmpty()) {
            null
        } else {
            {
                viewModelScope.launch {
                    repository.mutate { data ->
                        data.copy(
                            folders = data.folders.filterNot { it.id == folder.id } + folder,
                            notes = data.notes.map { note ->
                                val original = affected.firstOrNull { it.id == note.id }
                                if (original != null) note.copy(folderId = original.folderId) else note
                            },
                        )
                    }
                }
            }
        }
        send(
            NotesEvent.Message(
                NotesMessage.FolderDeleted(folder.name),
                undo?.let { NotesMessage.Undo },
                undo,
            ),
        )
    }

    fun markOnboardingSeen() {
        viewModelScope.launch {
            repository.mutate { data -> data.copy(onboardingSeen = true) }
        }
    }

    private fun findNote(id: String): Note? =
        _uiState.value.data.notes.firstOrNull { it.id == id }

    private fun discardDraftIfEmpty(id: String?) {
        if (id == null || id !in draftNoteIds) return
        val note = findNote(id) ?: return
        if (note.isEmpty) {
            draftNoteIds.remove(id)
            viewModelScope.launch {
                repository.mutate { data ->
                    data.copy(notes = data.notes.filterNot { it.id == id })
                }
            }
        } else {
            draftNoteIds.remove(id)
        }
    }

    private fun send(event: NotesEvent) {
        _events.trySend(event)
    }
}
