package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.Kajian

fun List<Kajian>.findKajianById(kajianId: String): Kajian? {
    return firstOrNull { it.id == kajianId }
}
