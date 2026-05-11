package gbcorp.c362.gemnest.official.ui.state

data class GMNSTCartItemUiState(
    val productId: Int,
    val productTitle: String,
    val productPrice: Double,
    val quantity: Int,
    val productImageUrl: String? = null,
)