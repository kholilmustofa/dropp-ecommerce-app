package com.university.dropp.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.university.dropp.data.model.Product
import kotlinx.coroutines.tasks.await

class ProductRepository {
    private val firestore = FirebaseFirestore.getInstance()

    suspend fun getAllProducts(): List<Product> {
        return try {
            val snapshot = firestore.collection("products").get().await()
            snapshot.documents.map { doc ->
                Product(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    price = doc.getDouble("price") ?: 0.0,
                    description = doc.getString("description") ?: "",
                    imageUrl = doc.getString("imageUrl") ?: "",
                    category = doc.getString("category") ?: "",
                    stock = doc.getLong("stock")?.toInt() ?: 0,
                    rating = doc.getDouble("rating") ?: 0.0,
                    reviewCount = doc.getLong("reviewCount")?.toInt() ?: 0
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getProductsByCategory(category: String): List<Product> {
        return try {
            val snapshot = firestore.collection("products")
                .whereEqualTo("category", category)
                .get()
                .await()
            snapshot.documents.map { doc ->
                Product(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    price = doc.getDouble("price") ?: 0.0,
                    description = doc.getString("description") ?: "",
                    imageUrl = doc.getString("imageUrl") ?: "",
                    category = doc.getString("category") ?: "",
                    stock = doc.getLong("stock")?.toInt() ?: 0,
                    rating = doc.getDouble("rating") ?: 0.0,
                    reviewCount = doc.getLong("reviewCount")?.toInt() ?: 0
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getProductById(productId: String): Product? {
        return try {
            val doc = firestore.collection("products").document(productId).get().await()
            Product(
                id = doc.id,
                name = doc.getString("name") ?: "",
                price = doc.getDouble("price") ?: 0.0,
                description = doc.getString("description") ?: "",
                imageUrl = doc.getString("imageUrl") ?: "",
                category = doc.getString("category") ?: "",
                stock = doc.getLong("stock")?.toInt() ?: 0,
                rating = doc.getDouble("rating") ?: 0.0,
                reviewCount = doc.getLong("reviewCount")?.toInt() ?: 0
            )
        } catch (e: Exception) {
            null
        }
    }
}
