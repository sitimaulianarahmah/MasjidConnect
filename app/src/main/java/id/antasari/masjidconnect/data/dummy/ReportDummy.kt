package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.*

object ReportDummy {

    fun getReports(): List<Report> {
        return listOf(
            Report(
                id = "r1",
                title = "Kerusakan Sound System",
                category = "Fasilitas",
                location = "Ruang Utama",
                description = "Sound system tidak berfungsi dengan baik.",
                status = ReportStatus.IN_PROGRESS,
                priority = ReportPriority.HIGH,
                reportedBy = "u1",
                reportedByName = "Ahmad",
                reportedDate = "2025-01-10",
                timeline = listOf(
                    ReportTimeline(
                        status = "Laporan Diterima",
                        date = "2025-01-10",
                        time = "09:00",
                        isCompleted = true
                    ),
                    ReportTimeline(
                        status = "Sedang Diproses",
                        date = "2025-01-11",
                        time = "10:30",
                        isCompleted = true
                    )
                )
            ),
            Report(
                id = "r2",
                title = "Lampu Mati",
                category = "Listrik",
                location = "Tempat Wudhu",
                description = "Lampu mati sejak semalam.",
                status = ReportStatus.PENDING,
                priority = ReportPriority.MEDIUM,
                reportedBy = "u2",
                reportedByName = "Siti",
                reportedDate = "2025-01-12"
            )
        )
    }
}
