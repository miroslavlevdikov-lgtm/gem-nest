package gbcorp.c362.gemnest.official.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c362.gemnest.official.data.model.Product
import gbcorp.c362.gemnest.official.data.repository.GMNSTCartRepository
import gbcorp.c362.gemnest.official.data.repository.GMNSTProductRepository
import gbcorp.c362.gemnest.official.ui.state.GMNSTDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GMNSTProductDetailsViewModel(
    private val productRepository: GMNSTProductRepository,
    private val cartRepository: GMNSTCartRepository,
) : ViewModel() {
    private val _productDetailState =
        MutableStateFlow<GMNSTDataUiState<Product>>(GMNSTDataUiState.Initial)
    val productDetailsState: StateFlow<GMNSTDataUiState<Product>>
        get() = _productDetailState.asStateFlow()

    fun observeProductDetails(productId: Int) {
        viewModelScope.launch {
            productRepository.observeById(productId).collect { product ->
                _productDetailState.update {
                    GMNSTDataUiState.from(product)
                }
            }
        }
    }

    fun addProductToCart() {
        viewModelScope.launch {
            val state = _productDetailState.value
            if (state is GMNSTDataUiState.Populated) {
                cartRepository.incrementProductQuantityOrAdd(state.data)
            }
        }
    }
}