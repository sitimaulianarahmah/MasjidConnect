package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.User

fun User.isAdminUser(): Boolean = isAdmin

fun User.displayName(): String = name.ifEmpty { "Pengguna" }
