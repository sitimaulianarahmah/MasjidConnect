package id.antasari.masjidconnect.ui.report

@Composable
fun ReportHistoryScreen(
    viewModel: ReportViewModel = viewModel(),
    onReportClick: (String) -> Unit
) {
    val state = viewModel.loadReports()

    LazyColumn {
        items(state.reports) { report ->
            ListItem(
                headlineText = { Text(report.title) },
                supportingText = { Text(report.status) },
                modifier = Modifier.clickable {
                    onReportClick(report.id)
                }
            )
        }
    }
}
