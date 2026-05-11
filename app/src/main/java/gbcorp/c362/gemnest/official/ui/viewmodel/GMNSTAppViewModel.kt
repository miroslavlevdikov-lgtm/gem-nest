package gbcorp.c362.gemnest.official.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c362.gemnest.official.data.repository.GMNSTCartRepository
import gbcorp.c362.gemnest.official.ui.state.GMNSTDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GMNSTAppViewModel(
    private val cartRepository: GMNSTCartRepository,
) : ViewModel() {
    private val _cartPopulatedState =
        MutableStateFlow<GMNSTDataUiState<Unit>>(GMNSTDataUiState.Initial)
    val cartPopulatedState: StateFlow<GMNSTDataUiState<Unit>>
        get() = _cartPopulatedState.asStateFlow()

    private val _itemsInCartState = MutableStateFlow<Int>(0)
    val itemsInCartState: StateFlow<Int>
        get() = _itemsInCartState.asStateFlow()

    init {
        observeCart()
    }

    private fun observeCart() {
        viewModelScope.launch {
            cartRepository.observeAll().collect { items ->
                _cartPopulatedState.update {
                    if (items.isNotEmpty()) {
                        GMNSTDataUiState.Populated(Unit)
                    } else {
                        GMNSTDataUiState.Empty
                    }
                }
                _itemsInCartState.update { items.sumOf { it.quantity } }
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.deleteAll()
        }
    }
}