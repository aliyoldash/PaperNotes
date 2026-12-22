package com.papernotes.data

import kotlinx.serialization.json.Json

/**
 * Stable, versioned JSON representation for the local note store.
 * Decoding is intentionally forgiving so a field added by a future build does not
 * prevent an older build from opening the notebook.
 */
object NotesCodec {
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
        isLenient = false
    }

    fun encode(data: NotesData): String = json.encodeToString(NotesData.serializer(), data)

    fun decode(raw: String): NotesData? = runCatching {
        json.decodeFromString(NotesData.serializer(), raw)
    }.getOrNull()
}
