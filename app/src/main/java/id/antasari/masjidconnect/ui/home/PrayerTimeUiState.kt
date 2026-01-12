package id.antasari.masjidconnect.ui.home

import id.antasari.masjidconnect.data.model.PrayerTime

data class PrayerTimeUiState(
    val isLoading: Boolean = false,
    val prayerTime: PrayerTime = PrayerTime(),
    val errorMessage: String? = null
)
