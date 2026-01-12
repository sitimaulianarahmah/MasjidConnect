package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.Announcement

fun List<Announcement>.findById(id: String): Announcement? {
    return this.firstOrNull { it.id == id }
}
