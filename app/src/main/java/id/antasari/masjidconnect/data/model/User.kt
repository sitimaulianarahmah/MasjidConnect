package id.antasari.masjidconnect.data.model

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val address: String = "",
    val profileImageUrl: String = "",
    val isAdmin: Boolean = false,
    val reportsCount: Int = 0,
    val kajianAttended: Int = 0
)
