package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.Report

fun List<Report>.findReportById(reportId: String): Report? {
    return firstOrNull { it.id == reportId }
}
