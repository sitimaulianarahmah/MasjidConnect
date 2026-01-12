package id.antasari.masjidconnect.ui.home

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.PrayerTimeDummy

class PrayerTimeViewModel : ViewModel() {

    fun loadTodayPrayerTime(): PrayerTimeUiState {
        return PrayerTimeUiState(
            prayerTime = PrayerTimeDummy.today()
        )
    }
}
