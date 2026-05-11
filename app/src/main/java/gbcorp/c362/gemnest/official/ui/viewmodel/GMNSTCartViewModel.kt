package gbcorp.c362.gemnest.official.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c362.gemnest.official.data.repository.GMNSTCartRepository
import gbcorp.c362.gemnest.official.data.repository.GMNSTProductRepository
import gbcorp.c362.gemnest.official.ui.state.GMNSTCartItemUiState
import gbcorp.c362.gemnest.official.ui.state.GMNSTDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class GMNSTCartViewModel(
    private val cartRepository: GMNSTCartRepository,
    private val productRepository: GMNSTProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<GMNSTDataUiState<List<GMNSTCartItemUiState>>>(GMNSTDataUiState.Initial)
    val cartItemsState: StateFlow<GMNSTDataUiState<List<GMNSTCartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.id]?.let { product ->
                        GMNSTCartItemUiState(
                            productId = product.id,
                            productTitle = product.title,
                            productPrice = product.price,
                            quantity = cartItem.quantity,
                            productImageUrl = product.imageUrl,
                        )
                    }
                }

                if (uiItems.isEmpty()) GMNSTDataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    GMNSTDataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun deleteFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(productId)
        }
    }

    fun decrementItemInCart(productId: Int) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product)
            }
        }
    }

    private fun calculateTotalPrice(items: List<GMNSTCartItemUiState>): Double = items.sumOf { item ->
        item.productPrice * item.quantity
    }
}