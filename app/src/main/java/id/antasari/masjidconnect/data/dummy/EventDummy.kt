package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.Event

object EventDummy {

    fun getEvents(): List<Event> {
        return listOf(
            Event(
                id = "1",
                title = "Tabligh Akbar",
                description = "Tabligh Akbar bersama Ustadz ternama.",
                date = "2025-02-15",
                startTime = "08:00",
                endTime = "11:00",
                location = "Masjid Raya Antasari",
                maxParticipants = 500,
                currentParticipants = 250,
                category = "Kajian Akbar",
                organizer = "DKM Masjid",
                contactPerson = "08123456789"
            ),
            Event(
                id = "2",
                title = "Buka Puasa Bersama",
                description = "Acara buka puasa bersama jamaah.",
                date = "2025-03-10",
                startTime = "17:30",
                endTime = "19:00",
                location = "Aula Masjid",
                isFree = true,
                category = "Sosial",
                organizer = "Remaja Masjid"
            )
        )
    }
}
