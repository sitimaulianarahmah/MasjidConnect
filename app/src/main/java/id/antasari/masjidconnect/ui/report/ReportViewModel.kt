package id.antasari.masjidconnect.ui.report

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.ReportDummy
import id.antasari.masjidconnect.data.mapper.findReportById

class ReportViewModel : ViewModel() {

    fun loadReports(): ReportUiState {
        return ReportUiState(
            reports = ReportDummy.getReports()
        )
    }

    fun loadReportDetail(reportId: String): ReportUiState {
        val reports = ReportDummy.getReports()
        return ReportUiState(
            reports = reports,
            selectedReport = reports.findReportById(reportId)
        )
    }
}
