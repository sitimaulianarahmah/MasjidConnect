package id.antasari.masjidconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import id.antasari.masjidconnect.ui.theme.MasjidConnectTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MasjidConnectTheme {
                MasjidConnectApp()
            }
        }
    }
}
