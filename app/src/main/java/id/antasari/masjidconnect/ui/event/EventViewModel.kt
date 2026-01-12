package id.antasari.masjidconnect.ui.event

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.EventDummy

class EventViewModel : ViewModel() {

    fun loadEvents(): EventUiState {
        return EventUiState(
            isLoading = false,
            events = EventDummy.getEvents()
        )
    }
}
