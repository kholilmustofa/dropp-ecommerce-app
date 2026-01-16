package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.university.dropp.data.model.Order
import com.university.dropp.data.model.OrderItem
import com.university.dropp.data.repository.CartRepository
import com.university.dropp.data.repository.OrderRepository
import kotlinx.coroutines.launch

class CheckoutViewModel : ViewModel() {
    private val orderRepository = OrderRepository()
    private val cartRepository = CartRepository()

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _orderSuccess = MutableLiveData<String?>()
    val orderSuccess: LiveData<String?> = _orderSuccess

    private val _orders = MutableLiveData<List<Order>>()
    val orders: LiveData<List<Order>> = _orders

    fun placeOrder(
        items: List<OrderItem>,
        totalPrice: Double,
        deliveryAddress: String,
        deliveryMethod: String
    ) {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            orderRepository.createOrder(items, totalPrice, deliveryAddress, deliveryMethod).fold(
                onSuccess = { orderId ->
                    // Clear cart after successful order
                    cartRepository.clearCart()
                    _orderSuccess.value = orderId
                    _loading.value = false
                },
                onFailure = { exception ->
                    _error.value = exception.message
                    _loading.value = false
                }
            )
        }
    }

    fun loadOrders() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            orderRepository.getUserOrders().fold(
                onSuccess = { orderList ->
                    _orders.value = orderList
                    _loading.value = false
                },
                onFailure = { exception ->
                    _error.value = exception.message
                    _loading.value = false
                }
            )
        }
    }

    fun resetOrderSuccess() {
        _orderSuccess.value = null
    }
}
