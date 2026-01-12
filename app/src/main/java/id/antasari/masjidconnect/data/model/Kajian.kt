package id.antasari.masjidconnect.data.model

data class Kajian(
    val id: String = "",
    val title: String = "",
    val speaker: Speaker = Speaker(),
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val location: String = "",
    val description: String = "",
    val topic: String = "",
    val category: String = "",
    val bannerUrl: String = "",
    val isRegular: Boolean = false,
    val maxParticipants: Int = 0,
    val currentParticipants: Int = 0
)

data class Speaker(
    val id: String = "",
    val name: String = "",
    val title: String = "",
    val education: String = "",
    val expertise: String = "",
    val phone: String = "",
    val email: String = "",
    val photoUrl: String = "",
    val kajianCount: Int = 0
)