package com.university.dropp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.university.dropp.data.model.FavoriteItem
import com.university.dropp.data.model.Product
import kotlinx.coroutines.tasks.await

class FavoriteRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val favoritesCollection = db.collection("favorites")
    private val productsCollection = db.collection("products")

    suspend fun addToFavorites(productId: String): Result<String> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            // Check if already exists
            val existing = favoritesCollection
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .await()
            
            if (!existing.isEmpty) {
                return Result.failure(Exception("Already in favorites"))
            }
            
            val favoriteItem = hashMapOf(
                "userId" to userId,
                "productId" to productId,
                "timestamp" to System.currentTimeMillis()
            )
            
            val docRef = favoritesCollection.add(favoriteItem).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFromFavorites(productId: String): Result<Unit> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = favoritesCollection
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .await()
            
            for (document in querySnapshot.documents) {
                document.reference.delete().await()
            }
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserFavorites(): Result<List<FavoriteItem>> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = favoritesCollection
                .whereEqualTo("userId", userId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val favorites = mutableListOf<FavoriteItem>()
            
            for (document in querySnapshot.documents) {
                val productId = document.getString("productId") ?: continue
                
                // Fetch product details
                val productDoc = productsCollection.document(productId).get().await()
                val product = productDoc.toObject(Product::class.java)?.copy(id = productDoc.id)
                
                val favoriteItem = FavoriteItem(
                    id = document.id,
                    userId = document.getString("userId") ?: "",
                    productId = productId,
                    product = product,
                    timestamp = document.getLong("timestamp") ?: 0L
                )
                favorites.add(favoriteItem)
            }
            
            Result.success(favorites)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun isFavorite(productId: String): Result<Boolean> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = favoritesCollection
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .await()
            
            Result.success(!querySnapshot.isEmpty)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun clearAllFavorites(): Result<Unit> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = favoritesCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
            
            for (document in querySnapshot.documents) {
                document.reference.delete().await()
            }
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
