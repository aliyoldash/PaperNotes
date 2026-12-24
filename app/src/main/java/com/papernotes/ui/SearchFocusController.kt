package com.papernotes.ui

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** Lets window-level desktop shortcuts (Ctrl+F) focus the in-app search field. */
class SearchFocusController {
    private val _requests = MutableStateFlow(0)
    val requests = _requests.asStateFlow()

    fun request() {
        _requests.update { it + 1 }
    }
}
