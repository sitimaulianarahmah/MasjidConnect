package id.antasari.masjidconnect.ui.kajian

import androidx.lifecycle.ViewModel
import id.antasari.masjidconnect.data.dummy.KajianDummy

class KajianViewModel : ViewModel() {

    fun loadKajian(): KajianUiState {
        return KajianUiState(
            kajianList = KajianDummy.getKajianList()
        )
    }
}
