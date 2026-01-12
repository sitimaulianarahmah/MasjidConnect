package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.PrayerTime

fun PrayerTime.asList(): List<Pair<String, String>> {
    return listOf(
        "Subuh" to fajr,
        "Dzuhur" to dhuhr,
        "Ashar" to asr,
        "Maghrib" to maghrib,
        "Isya" to isha
    )
}
