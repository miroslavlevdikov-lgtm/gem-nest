package gbcorp.c362.gemnest.official.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import gbcorp.c362.gemnest.official.data.entity.GMNSTOrderEntity
import gbcorp.c362.gemnest.official.data.repository.GMNSTOrderRepository
import gbcorp.c362.gemnest.official.ui.state.GMNSTDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GMNSTOrderViewModel(
    private val orderRepository: GMNSTOrderRepository,
) : ViewModel() {
    private val _ordersState =
        MutableStateFlow<GMNSTDataUiState<List<GMNSTOrderEntity>>>(GMNSTDataUiState.Initial)
    val ordersState: StateFlow<GMNSTDataUiState<List<GMNSTOrderEntity>>>
        get() = _ordersState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            orderRepository.observeAll().collect { orders ->
                _ordersState.update { GMNSTDataUiState.from(orders) }
            }
        }
    }

    fun deleteOrder(orderNumber: String) {
        viewModelScope.launch {
            orderRepository.deleteByNumber(orderNumber)
        }
    }
}