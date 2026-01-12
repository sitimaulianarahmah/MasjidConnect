package id.antasari.masjidconnect.ui.kajian

import id.antasari.masjidconnect.data.model.Kajian

data class KajianUiState(
    val isLoading: Boolean = false,
    val kajianList: List<Kajian> = emptyList(),
    val errorMessage: String? = null
)
