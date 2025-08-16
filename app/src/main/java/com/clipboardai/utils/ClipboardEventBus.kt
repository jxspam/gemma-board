package com.clipboardai.utils

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/**
 * Event bus for real-time clipboard updates across the app
 */
object ClipboardEventBus {
    
    sealed class Event {
        data class ItemAdded(val itemId: Long) : Event()
        data class ItemUpdated(val itemId: Long) : Event()
        data class ItemDeleted(val itemId: Long) : Event()
        object RefreshAll : Event()
    }
    
    private val _events = MutableSharedFlow<Event>(replay = 0)
    val events: SharedFlow<Event> = _events.asSharedFlow()
    
    suspend fun emit(event: Event) {
        _events.emit(event)
    }
}
