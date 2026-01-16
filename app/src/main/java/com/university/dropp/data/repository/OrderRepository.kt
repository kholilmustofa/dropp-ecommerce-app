package com.university.dropp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.university.dropp.data.model.Order
import com.university.dropp.data.model.OrderItem
import kotlinx.coroutines.tasks.await

class OrderRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val ordersCollection = db.collection("orders")

    suspend fun createOrder(
        items: List<OrderItem>,
        totalPrice: Double,
        deliveryAddress: String,
        deliveryMethod: String
    ): Result<String> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val orderData = hashMapOf(
                "userId" to userId,
                "items" to items.map { item ->
                    hashMapOf(
                        "productId" to item.productId,
                        "productName" to item.productName,
                        "productPrice" to item.productPrice,
                        "productImageUrl" to item.productImageUrl,
                        "quantity" to item.quantity
                    )
                },
                "totalPrice" to totalPrice,
                "deliveryAddress" to deliveryAddress,
                "deliveryMethod" to deliveryMethod,
                "timestamp" to System.currentTimeMillis(),
                "status" to "Pending"
            )
            
            val docRef = ordersCollection.add(orderData).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserOrders(): Result<List<Order>> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = ordersCollection
                .whereEqualTo("userId", userId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val orders = querySnapshot.documents.mapNotNull { document ->
                try {
                    val itemsList = document.get("items") as? List<HashMap<String, Any>> ?: emptyList()
                    val orderItems = itemsList.map { itemMap ->
                        OrderItem(
                            productId = itemMap["productId"] as? String ?: "",
                            productName = itemMap["productName"] as? String ?: "",
                            productPrice = (itemMap["productPrice"] as? Number)?.toDouble() ?: 0.0,
                            productImageUrl = itemMap["productImageUrl"] as? String ?: "",
                            quantity = (itemMap["quantity"] as? Number)?.toInt() ?: 1
                        )
                    }
                    
                    Order(
                        id = document.id,
                        userId = document.getString("userId") ?: "",
                        items = orderItems,
                        totalPrice = document.getDouble("totalPrice") ?: 0.0,
                        deliveryAddress = document.getString("deliveryAddress") ?: "",
                        deliveryMethod = document.getString("deliveryMethod") ?: "Standard Delivery",
                        timestamp = document.getLong("timestamp") ?: 0L,
                        status = document.getString("status") ?: "Pending"
                    )
                } catch (e: Exception) {
                    null
                }
            }
            
            Result.success(orders)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getOrderById(orderId: String): Result<Order?> {
        return try {
            val document = ordersCollection.document(orderId).get().await()
            
            if (!document.exists()) {
                return Result.success(null)
            }
            
            val itemsList = document.get("items") as? List<HashMap<String, Any>> ?: emptyList()
            val orderItems = itemsList.map { itemMap ->
                OrderItem(
                    productId = itemMap["productId"] as? String ?: "",
                    productName = itemMap["productName"] as? String ?: "",
                    productPrice = (itemMap["productPrice"] as? Number)?.toDouble() ?: 0.0,
                    productImageUrl = itemMap["productImageUrl"] as? String ?: "",
                    quantity = (itemMap["quantity"] as? Number)?.toInt() ?: 1
                )
            }
            
            val order = Order(
                id = document.id,
                userId = document.getString("userId") ?: "",
                items = orderItems,
                totalPrice = document.getDouble("totalPrice") ?: 0.0,
                deliveryAddress = document.getString("deliveryAddress") ?: "",
                deliveryMethod = document.getString("deliveryMethod") ?: "Standard Delivery",
                timestamp = document.getLong("timestamp") ?: 0L,
                status = document.getString("status") ?: "Pending"
            )
            
            Result.success(order)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
