package com.university.dropp.data.model

data class Order(
    val id: String = "",
    val userId: String = "",
    val items: List<OrderItem> = emptyList(),
    val totalPrice: Double = 0.0,
    val deliveryAddress: String = "",
    val deliveryMethod: String = "Standard Delivery",
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "Pending" // Pending, Processing, Shipped, Delivered
)
