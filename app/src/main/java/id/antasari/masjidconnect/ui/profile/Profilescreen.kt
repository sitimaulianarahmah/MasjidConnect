package id.antasari.masjidconnect.ui.notification

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun NotificationsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Notifikasi") })
        }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Belum ada notifikasi")
        }
    }
}
