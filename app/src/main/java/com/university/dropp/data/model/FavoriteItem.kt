package com.university.dropp.data.model

data class FavoriteItem(
    val id: String = "",
    val userId: String = "",
    val productId: String = "",
    val product: Product? = null,
    val timestamp: Long = System.currentTimeMillis()
)
