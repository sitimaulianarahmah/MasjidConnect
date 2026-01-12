package id.antasari.masjidconnect.data.model

data class PrayerTime(
    val date: String = "",
    val fajr: String = "04:45",
    val dhuhr: String = "12:15",
    val asr: String = "15:30",
    val maghrib: String = "18:15",
    val isha: String = "19:30"
)