package id.antasari.masjidconnect.ui.announcement

import id.antasari.masjidconnect.data.model.Announcement

data class AnnouncementUiState(
    val isLoading: Boolean = false,
    val announcements: List<Announcement> = emptyList(),
    val errorMessage: String? = null
)
