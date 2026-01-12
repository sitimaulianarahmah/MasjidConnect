package id.antasari.masjidconnect.data.dummy

import id.antasari.masjidconnect.data.model.Kajian
import id.antasari.masjidconnect.data.model.Speaker

object KajianDummy {

    private val speaker1 = Speaker(
        id = "sp1",
        name = "Ustadz Ahmad Fauzi",
        title = "Lc., M.A",
        education = "Universitas Al-Azhar",
        expertise = "Fiqh & Aqidah",
        phone = "08123456789",
        email = "ahmad@masjid.id",
        kajianCount = 25
    )

    private val speaker2 = Speaker(
        id = "sp2",
        name = "Ustadzah Aisyah Rahmah",
        title = "M.Pd",
        education = "UIN Antasari",
        expertise = "Tarbiyah Islamiyah",
        phone = "08987654321",
        email = "aisyah@masjid.id",
        kajianCount = 18
    )

    fun getKajianList(): List<Kajian> {
        return listOf(
            Kajian(
                id = "k1",
                title = "Kajian Fiqih Muamalah",
                speaker = speaker1,
                date = "2025-02-01",
                startTime = "08:00",
                endTime = "10:00",
                location = "Masjid Utama",
                topic = "Muamalah",
                category = "Kajian Umum",
                isRegular = true,
                maxParticipants = 200,
                currentParticipants = 120
            ),
            Kajian(
                id = "k2",
                title = "Kajian Pendidikan Anak",
                speaker = speaker2,
                date = "2025-02-05",
                startTime = "09:00",
                endTime = "11:00",
                location = "Aula Masjid",
                topic = "Pendidikan",
                category = "Kajian Keluarga",
                maxParticipants = 150,
                currentParticipants = 80
            )
        )
    }

    fun getSpeakers(): List<Speaker> {
        return listOf(speaker1, speaker2)
    }
}
