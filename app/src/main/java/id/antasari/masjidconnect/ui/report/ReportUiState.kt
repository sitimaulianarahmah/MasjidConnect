package id.antasari.masjidconnect.ui.report

import id.antasari.masjidconnect.data.model.Report

data class ReportUiState(
    val isLoading: Boolean = false,
    val reports: List<Report> = emptyList(),
    val selectedReport: Report? = null,
    val errorMessage: String? = null
)
