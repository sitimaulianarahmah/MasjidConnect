package id.antasari.masjidconnect.ui.report

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ReportDetailScreen(
    reportId: String,
    viewModel: ReportViewModel = viewModel()
) {
    val state = viewModel.loadReportDetail(reportId)

    state.selectedReport?.let { report ->
        Column(modifier = Modifier.padding(16.dp)) {
            Text(report.title, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(report.description)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Status: ${report.status}")
        }
    }
}
