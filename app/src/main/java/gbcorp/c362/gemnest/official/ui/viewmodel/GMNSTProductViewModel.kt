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

class GMNSTProductViewModel(
    private val productRepository: GMNSTProductRepository,
    private val cartRepository: GMNSTCartRepository,
) : ViewModel() {
    private val _productsState = MutableStateFlow<GMNSTDataUiState<List<Product>>>(GMNSTDataUiState.Initial)
    val productsState: StateFlow<GMNSTDataUiState<List<Product>>>
        get() = _productsState.asStateFlow()

    init {
        observeProducts()
    }

    private fun observeProducts() {
        viewModelScope.launch {
            productRepository.observeAll().collect { products ->
                _productsState.update { GMNSTDataUiState.from(products) }
            }
        }
    }

    fun addToCart(productId: Int) {
        viewModelScope.launch {
            val products = _productsState.value
            if (products is GMNSTDataUiState.Populated) {
                val product = products.data.find { it.id == productId } ?: return@launch
                cartRepository.incrementProductQuantityOrAdd(product)
            }
        }
    }
}