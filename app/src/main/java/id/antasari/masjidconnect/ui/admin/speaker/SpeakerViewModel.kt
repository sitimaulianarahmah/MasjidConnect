package id.antasari.masjidconnect.ui.admin.speaker

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.KajianDummy
import id.antasari.masjidconnect.data.model.Speaker

class SpeakerViewModel : ViewModel() {

    fun loadSpeakers(): List<Speaker> {
        return KajianDummy.getSpeakers()
    }
}
