package com.university.dropp.data.model

data class Product(
    val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val description: String = "",
    val imageUrl: String = "",
    val category: String = "", // T-Shirts, Hoodies, Bottoms, etc.
    val stock: Int = 0,
    val rating: Double = 0.0,
    val reviewCount: Int = 0
)