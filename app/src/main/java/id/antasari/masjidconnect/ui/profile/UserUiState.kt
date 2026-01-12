package id.antasari.masjidconnect.ui.profile

import id.antasari.masjidconnect.data.model.User

data class UserUiState(
    val isLoading: Boolean = false,
    val user: User = User(),
    val errorMessage: String? = null
)
