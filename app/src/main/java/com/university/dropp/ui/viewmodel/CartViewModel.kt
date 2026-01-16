package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.university.dropp.data.model.CartItem
import com.university.dropp.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {
    private val repository = CartRepository()

    private val _cartItems = MutableLiveData<List<CartItem>>()
    val cartItems: LiveData<List<CartItem>> = _cartItems

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _totalPrice = MutableLiveData<Double>()
    val totalPrice: LiveData<Double> = _totalPrice

    private val _cartItemCount = MutableLiveData<Int>()
    val cartItemCount: LiveData<Int> = _cartItemCount

    fun loadCart() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            repository.getUserCart().fold(
                onSuccess = { items ->
                    _cartItems.value = items
                    calculateTotalPrice(items)
                    _loading.value = false
                },
                onFailure = { exception ->
                    _error.value = exception.message
                    _loading.value = false
                }
            )
        }
    }

    fun addToCart(productId: String, quantity: Int = 1) {
        viewModelScope.launch {
            repository.addToCart(productId, quantity).fold(
                onSuccess = {
                    loadCart() // Refresh cart
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun updateQuantity(cartItemId: String, quantity: Int) {
        viewModelScope.launch {
            repository.updateCartItemQuantity(cartItemId, quantity).fold(
                onSuccess = {
                    loadCart() // Refresh cart
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun removeFromCart(cartItemId: String) {
        viewModelScope.launch {
            repository.removeFromCart(cartItemId).fold(
                onSuccess = {
                    loadCart() // Refresh cart
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart().fold(
                onSuccess = {
                    loadCart() // Refresh cart
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    fun loadCartItemCount() {
        viewModelScope.launch {
            repository.getCartItemCount().fold(
                onSuccess = { count ->
                    _cartItemCount.value = count
                },
                onFailure = { exception ->
                    _error.value = exception.message
                }
            )
        }
    }

    private fun calculateTotalPrice(items: List<CartItem>) {
        val total = items.sumOf { it.getTotalPrice() }
        _totalPrice.value = total
    }
}
