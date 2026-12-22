package com.papernotes.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class NotesRepository(private val store: NotesStore) {

    private val _data = MutableStateFlow(
        store.load() ?: SampleData.initial().also(store::save),
    )
    val data: StateFlow<NotesData> = _data.asStateFlow()

    private val writeMutex = Mutex()

    suspend fun mutate(transform: (NotesData) -> NotesData) {
        writeMutex.withLock {
            val next = transform(_data.value)
            _data.value = next
            withContext(Dispatchers.IO) { store.save(next) }
        }
    }
}
