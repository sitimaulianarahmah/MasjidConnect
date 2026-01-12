package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.PrayerTime

object PrayerTimeDummy {

    fun today(): PrayerTime {
        return PrayerTime(
            date = "2025-01-15",
            fajr = "04:45",
            dhuhr = "12:15",
            asr = "15:30",
            maghrib = "18:15",
            isha = "19:30"
        )
    }
}
