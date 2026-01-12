package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.Announcement

object AnnouncementDummy {

    fun getAnnouncements(): List<Announcement> {
        return listOf(
            Announcement(
                id = "1",
                title = "Pemberitahuan Jadwal Kajian",
                content = "Kajian rutin akan dilaksanakan setiap Jumat.",
                publishedDate = "2025-01-10",
                views = 120,
                isHighlighted = true
            ),
            Announcement(
                id = "2",
                title = "Libur Kegiatan Masjid",
                content = "Masjid libur sementara karena renovasi.",
                publishedDate = "2025-01-05",
                views = 89
            )
        )
    }
}
