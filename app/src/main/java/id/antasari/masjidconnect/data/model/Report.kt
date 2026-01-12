package id.antasari.masjidconnect.data.model

data class Report(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val location: String = "",
    val description: String = "",
    val imageUrls: List<String> = emptyList(),
    val status: ReportStatus = ReportStatus.PENDING,
    val priority: ReportPriority = ReportPriority.MEDIUM,
    val reportedBy: String = "",
    val reportedByName: String = "",
    val reportedDate: String = "",
    val adminComment: String = "",
    val timeline: List<ReportTimeline> = emptyList()
)

enum class ReportStatus {
    PENDING, IN_PROGRESS, COMPLETED, REJECTED
}

enum class ReportPriority {
    LOW, MEDIUM, HIGH
}

data class ReportTimeline(
    val status: String = "",
    val date: String = "",
    val time: String = "",
    val isCompleted: Boolean = false
)