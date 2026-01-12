package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.User

object UserDummy {

    fun currentUser(): User {
        return User(
            id = "u1",
            name = "Ahmad Fauzi",
            email = "ahmad@email.com",
            phone = "08123456789",
            address = "Banjarmasin",
            isAdmin = false,
            reportsCount = 3,
            kajianAttended = 7
        )
    }

    fun adminUser(): User {
        return User(
            id = "admin1",
            name = "Admin Masjid",
            email = "admin@masjid.id",
            isAdmin = true
        )
    }
}
