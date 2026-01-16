package com.university.dropp.data.model

data class CartItem(
    val id: String = "",
    val userId: String = "",
    val productId: String = "",
    val product: Product? = null,
    val quantity: Int = 1,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun getTotalPrice(): Double {
        return (product?.price ?: 0.0) * quantity
    }
}