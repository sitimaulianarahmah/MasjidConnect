package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.Event

fun List<Event>.findEventById(eventId: String): Event? {
    return firstOrNull { it.id == eventId }
}
