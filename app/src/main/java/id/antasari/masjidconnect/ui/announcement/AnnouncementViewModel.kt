package id.antasari.masjidconnect.ui.announcement

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.AnnouncementDummy

class AnnouncementViewModel : ViewModel() {

    fun loadAnnouncements(): AnnouncementUiState {
        return AnnouncementUiState(
            isLoading = false,
            announcements = AnnouncementDummy.getAnnouncements()
        )
    }
}
