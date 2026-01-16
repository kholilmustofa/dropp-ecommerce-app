package com.university.dropp.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class OrderItem(
    val productId: String = "",
    val productName: String = "",
    val productPrice: Double = 0.0,
    val productImageUrl: String = "",
    val quantity: Int = 1
) : Parcelable {
    fun getTotalPrice(): Double {
        return productPrice * quantity
    }
}
