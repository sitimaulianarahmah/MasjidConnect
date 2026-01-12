package id.antasari.masjidconnect.navigation

sealed class Screen(val route: String) {

    /* ================= AUTH & ONBOARDING ================= */

    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")

    /* ================= USER CORE ================= */

    object Home : Screen("home")

    // Kajian
    object KajianList : Screen("kajian_list")
    object KajianDetail : Screen("kajian_detail/{kajianId}") {
        fun createRoute(kajianId: String): String =
            "kajian_detail/$kajianId"
    }

    // Event
    object EventList : Screen("event_list")
    object EventDetail : Screen("event_detail/{eventId}") {
        fun createRoute(eventId: String): String =
            "event_detail/$eventId"
    }

    // Announcement
    object AnnouncementList : Screen("announcement_list")
    object AnnouncementDetail : Screen("announcement_detail/{announcementId}") {
        fun createRoute(announcementId: String): String =
            "announcement_detail/$announcementId"
    }

    // Report
    object ReportForm : Screen("report_form")
    object ReportPreview : Screen("report_preview")
    object ReportHistory : Screen("report_history")
    object ReportDetail : Screen("report_detail/{reportId}") {
        fun createRoute(reportId: String): String =
            "report_detail/$reportId"
    }

    // Profile
    object Profile : Screen("profile")
    object EditProfile : Screen("edit_profile")

    /* ================= ADMIN CORE ================= */

    object AdminDashboard : Screen("admin_dashboard")

    object AdminReportList : Screen("admin_report_list")
    object AdminReportDetail : Screen("admin_report_detail/{reportId}") {
        fun createRoute(reportId: String): String =
            "admin_report_detail/$reportId"
    }

    object AdminKajianList : Screen("admin_kajian_list")
    object AdminKajianForm : Screen("admin_kajian_form?kajianId={kajianId}") {
        fun createRoute(kajianId: String? = null): String =
            if (kajianId != null)
                "admin_kajian_form?kajianId=$kajianId"
            else
                "admin_kajian_form"
    }

    object AdminEventList : Screen("admin_event_list")
    object AdminEventForm : Screen("admin_event_form?eventId={eventId}") {
        fun createRoute(eventId: String? = null): String =
            if (eventId != null)
                "admin_event_form?eventId=$eventId"
            else
                "admin_event_form"
    }

    object AdminAnnouncementList : Screen("admin_announcement_list")
    object AdminAnnouncementForm :
        Screen("admin_announcement_form?announcementId={announcementId}") {
        fun createRoute(announcementId: String? = null): String =
            if (announcementId != null)
                "admin_announcement_form?announcementId=$announcementId"
            else
                "admin_announcement_form"
    }

    object AdminSpeakerList : Screen("admin_speaker_list")
    object AdminSettings : Screen("admin_settings")

    /* ================= STATE ================= */

    object NoInternet : Screen("no_internet")
    object EmptyState : Screen("empty_state")
    object Notifications : Screen("notifications")
    
}
