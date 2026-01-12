package id.antasari.masjidconnect.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import id.antasari.masjidconnect.R

sealed class BottomNavItem(
    val screen: Screen,
    val icon: ImageVector,
    @StringRes val labelRes: Int
) {

    object Home : BottomNavItem(
        screen = Screen.Home,
        icon = Icons.Default.Home,
        labelRes = R.string.home
    )

    object Report : BottomNavItem(
        screen = Screen.ReportHistory,
        icon = Icons.Default.Description,
        labelRes = R.string.reports
    )

    object Kajian : BottomNavItem(
        screen = Screen.KajianList,
        icon = Icons.Default.CalendarMonth,
        labelRes = R.string.kajian
    )

    object Notification : BottomNavItem(
        screen = Screen.Notifications,
        icon = Icons.Default.Notifications,
        labelRes = R.string.notification
    )

    object Profile : BottomNavItem(
        screen = Screen.Profile,
        icon = Icons.Default.Person,
        labelRes = R.string.profile
    )
}
