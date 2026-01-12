package id.antasari.masjidconnect.ui.event

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun EventListScreen(
    viewModel: EventViewModel = viewModel(),
    onEventClick: (String) -> Unit
) {
    val state = viewModel.loadEvents()

    LazyColumn {
        items(state.events) { event ->
            ListItem(
                headlineText = { Text(event.title) },
                supportingText = { Text(event.date) },
                modifier = Modifier.clickable {
                    onEventClick(event.id)
                }
            )
            Divider()
        }
    }
}
