package id.antasari.masjidconnect.ui.profile

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.UserDummy

class UserViewModel : ViewModel() {

    fun loadUser(): UserUiState {
        return UserUiState(
            user = UserDummy.currentUser()
        )
    }

    fun loadAdmin(): UserUiState {
        return UserUiState(
            user = UserDummy.adminUser()
        )
    }
}
