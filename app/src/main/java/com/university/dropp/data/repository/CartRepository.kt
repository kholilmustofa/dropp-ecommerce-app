package com.university.dropp.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.university.dropp.data.model.CartItem
import com.university.dropp.data.model.Product
import kotlinx.coroutines.tasks.await

class CartRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()
    private val cartsCollection = db.collection("carts")
    private val productsCollection = db.collection("products")

    suspend fun addToCart(productId: String, quantity: Int = 1): Result<String> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            // Check if product already in cart
            val existing = cartsCollection
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .await()
            
            if (!existing.isEmpty) {
                // Update quantity
                val doc = existing.documents[0]
                val currentQty = doc.getLong("quantity")?.toInt() ?: 1
                doc.reference.update("quantity", currentQty + quantity).await()
                return Result.success(doc.id)
            }
            
            val cartItem = hashMapOf(
                "userId" to userId,
                "productId" to productId,
                "quantity" to quantity,
                "timestamp" to System.currentTimeMillis()
            )
            
            val docRef = cartsCollection.add(cartItem).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateCartItemQuantity(cartItemId: String, quantity: Int): Result<Unit> {
        return try {
            if (quantity <= 0) {
                cartsCollection.document(cartItemId).delete().await()
            } else {
                cartsCollection.document(cartItemId).update("quantity", quantity).await()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFromCart(cartItemId: String): Result<Unit> {
        return try {
            cartsCollection.document(cartItemId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getUserCart(): Result<List<CartItem>> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = cartsCollection
                .whereEqualTo("userId", userId)
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .get()
                .await()
            
            val cartItems = mutableListOf<CartItem>()
            
            for (document in querySnapshot.documents) {
                val productId = document.getString("productId") ?: continue
                
                // Fetch product details
                val productDoc = productsCollection.document(productId).get().await()
                val product = productDoc.toObject(Product::class.java)?.copy(id = productDoc.id)
                
                val cartItem = CartItem(
                    id = document.id,
                    userId = document.getString("userId") ?: "",
                    productId = productId,
                    product = product,
                    quantity = document.getLong("quantity")?.toInt() ?: 1,
                    timestamp = document.getLong("timestamp") ?: 0L
                )
                cartItems.add(cartItem)
            }
            
            Result.success(cartItems)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun clearCart(): Result<Unit> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = cartsCollection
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

    suspend fun getCartItemCount(): Result<Int> {
        return try {
            val userId = auth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))
            
            val querySnapshot = cartsCollection
                .whereEqualTo("userId", userId)
                .get()
                .await()
            
            var totalCount = 0
            for (document in querySnapshot.documents) {
                totalCount += document.getLong("quantity")?.toInt() ?: 0
            }
            
            Result.success(totalCount)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
