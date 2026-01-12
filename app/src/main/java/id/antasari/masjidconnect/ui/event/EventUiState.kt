package id.antasari.masjidconnect.ui.event

import id.antasari.masjidconnect.data.model.Event

data class EventUiState(
    val isLoading: Boolean = false,
    val events: List<Event> = emptyList(),
    val errorMessage: String? = null
)
