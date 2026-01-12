package id.antasari.masjidconnect.data.model

data class Announcement(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val publishedDate: String = "",
    val publishedBy: String = "Admin Masjid",
    val views: Int = 0,
    val imageUrl: String = "",
    val isHighlighted: Boolean = false
)