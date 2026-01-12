package id.antasari.masjidconnect.data.model

data class Event(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val date: String = "",
    val startTime: String = "",
    val endTime: String = "",
    val location: String = "",
    val imageUrl: String = "",
    val maxParticipants: Int = 0,
    val currentParticipants: Int = 0,
    val category: String = "",
    val isFree: Boolean = true,
    val price: Int = 0,
    val organizer: String = "",
    val contactPerson: String = "",
    val isOnlineRegistration: Boolean = true
)