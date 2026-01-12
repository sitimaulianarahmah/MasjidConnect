package id.antasari.masjidconnect.data.mapper

import id.antasari.masjidconnect.data.model.ReportPriority
import id.antasari.masjidconnect.data.model.ReportStatus

fun ReportStatus.toLabel(): String = when (this) {
    ReportStatus.PENDING -> "Menunggu"
    ReportStatus.IN_PROGRESS -> "Diproses"
    ReportStatus.COMPLETED -> "Selesai"
    ReportStatus.REJECTED -> "Ditolak"
}

fun ReportPriority.toLabel(): String = when (this) {
    ReportPriority.LOW -> "Rendah"
    ReportPriority.MEDIUM -> "Sedang"
    ReportPriority.HIGH -> "Tinggi"
}
