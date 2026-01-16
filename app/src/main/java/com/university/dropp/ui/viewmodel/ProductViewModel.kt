package com.university.dropp.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.university.dropp.data.model.Product
import com.university.dropp.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _product = MutableLiveData<Product?>()
    val product: LiveData<Product?> = _product

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private var allProducts: List<Product> = emptyList()

    fun loadProducts() {
        viewModelScope.launch {
            _loading.value = true
            allProducts = repository.getAllProducts()
            _products.value = allProducts
            _loading.value = false
        }
    }

    fun loadProduct(productId: String) {
        viewModelScope.launch {
            _loading.value = true
            _product.value = repository.getProductById(productId)
            _loading.value = false
        }
    }

    fun searchProducts(query: String) {
        val filteredProducts = allProducts.filter { product ->
            product.name.contains(query, ignoreCase = true)
        }
        _products.value = filteredProducts
    }

    fun filterByCategory(category: String) {
        viewModelScope.launch {
            _loading.value = true
            if (category == "All") {
                _products.value = repository.getAllProducts()
            } else {
                _products.value = repository.getProductsByCategory(category)
            }
            _loading.value = false
        }
    }
}