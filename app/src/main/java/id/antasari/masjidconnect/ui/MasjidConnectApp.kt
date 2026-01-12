package id.antasari.masjidconnect.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import id.antasari.masjidconnect.navigation.MainScaffold
import id.antasari.masjidconnect.navigation.NavGraph

@Composable
fun MasjidConnectApp() {
    val navController = rememberNavController()

    // simulasi first launch (nanti bisa pakai DataStore)
    val isFirstLaunch = remember { true }

    MainScaffold(navController = navController) {
        NavGraph(
            navController = navController,
            isFirstLaunch = isFirstLaunch,
            onFirstLaunchCompleted = {}
        )
    }
}
