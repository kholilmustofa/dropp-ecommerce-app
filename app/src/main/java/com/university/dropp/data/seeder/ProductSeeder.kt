package com.university.dropp.data.seeder

import com.google.firebase.firestore.FirebaseFirestore
import com.university.dropp.data.model.Product
import kotlinx.coroutines.tasks.await

object ProductSeeder {
    
    private val firestore = FirebaseFirestore.getInstance()
    
    suspend fun seedProducts(): Result<String> {
        return try {
            val products = getSampleProducts()
            
            products.forEach { product ->
                firestore.collection("products")
                    .document(product.id)
                    .set(product)
                    .await()
            }
            
            Result.success("Successfully seeded ${products.size} products")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun getSampleProducts(): List<Product> {
        return listOf(
            // T-Shirts
            Product(
                id = "tshirt_001",
                name = "Street Flow Tee",
                price = 39.0,
                description = "Oversized clean drip. Break the streetwear code with the Street Flow Tee – built for movement, styled for the spotlight. Crafted from ultra-soft, breathable fabric.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Ft-shirt%2Fbaju%201.png?alt=media&token=9239bc3f-e07b-4eb6-91f6-907ac381caae",
                category = "T-Shirts",
                stock = 50,
                rating = 4.8,
                reviewCount = 1300
            ),
            Product(
                id = "tshirt_002",
                name = "Urban Classic Tee",
                price = 35.0,
                description = "Minimalist design meets maximum comfort. Perfect for everyday wear with a modern streetwear aesthetic.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Ft-shirt%2Fbaju2.png?alt=media&token=148651a6-dc49-42c9-959f-df0ac549fd68",
                category = "T-Shirts",
                stock = 75,
                rating = 4.6,
                reviewCount = 890
            ),
            Product(
                id = "tshirt_003",
                name = "Graphic Statement Tee",
                price = 42.0,
                description = "Bold graphics that speak volumes. Premium cotton blend with eye-catching designs for the confident dresser.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Ft-shirt%2Fbajuu2.png?alt=media&token=6bdcb619-ee96-42e2-a8db-87ad8b85537b",
                category = "T-Shirts",
                stock = 60,
                rating = 4.7,
                reviewCount = 1050
            ),
            
            // Hoodies
            Product(
                id = "hoodie_001",
                name = "FlexMode Hoodie",
                price = 69.0,
                description = "Built for daily flex. Premium fleece construction with adjustable drawstrings and kangaroo pocket. Your new go-to layer.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fhodie%2Fhodie1.png?alt=media&token=d8f53855-8e44-4a47-ac9a-105b73149c4a",
                category = "Hoodies",
                stock = 40,
                rating = 4.9,
                reviewCount = 2100
            ),
            Product(
                id = "hoodie_002",
                name = "Essential Pullover",
                price = 65.0,
                description = "Comfort meets style in this essential hoodie. Soft interior lining and relaxed fit for all-day wear.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fhodie%2Fjacket1.png?alt=media&token=29f4259b-03b3-45fe-9058-b2ac9a77f246",
                category = "Hoodies",
                stock = 55,
                rating = 4.7,
                reviewCount = 1650
            ),
            Product(
                id = "hoodie_003",
                name = "Tech Fleece Hoodie",
                price = 85.0,
                description = "Advanced fabric technology for superior warmth without the bulk. Sleek silhouette with modern details.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fhodie%2Fvest.png?alt=media&token=28a2eb80-70ad-45ba-a546-7e547f8972fe",
                category = "Hoodies",
                stock = 30,
                rating = 4.8,
                reviewCount = 980
            ),
            
            // Bottoms
            Product(
                id = "bottom_001",
                name = "Core Tactical Jacket",
                price = 79.0,
                description = "Built for movement. Multi-pocket design with water-resistant finish. Perfect for urban exploration.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fhodie%2Fhodie1.png?alt=media&token=d8f53855-8e44-4a47-ac9a-105b73149c4a",
                category = "Bottoms",
                stock = 35,
                rating = 4.6,
                reviewCount = 750
            ),
            Product(
                id = "bottom_002",
                name = "Skyline Vest",
                price = 88.0,
                description = "Layer up move easy. Lightweight insulation with sleek design. Ideal for transitional weather.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fhodie%2Fhodie1.png?alt=media&token=d8f53855-8e44-4a47-ac9a-105b73149c4a",
                category = "Bottoms",
                stock = 25,
                rating = 4.7,
                reviewCount = 620
            ),
            Product(
                id = "bottom_003",
                name = "Cargo Utility Pants",
                price = 72.0,
                description = "Function meets fashion. Multiple pockets and adjustable fit for the modern urban lifestyle.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Fbottoms%2Fcelana.png?alt=media&token=bd103de8-87c1-49fa-8c00-db52bab1ce15",
                category = "Bottoms",
                stock = 45,
                rating = 4.5,
                reviewCount = 890
            ),
            Product(
                id = "bottom_004",
                name = "Tapered Joggers",
                price = 58.0,
                description = "Comfort in motion. Soft cotton blend with elastic waistband and cuffs. Perfect for casual days.",
                imageUrl = "https://firebasestorage.googleapis.com/v0/b/artaku-finance-app.firebasestorage.app/o/products%2Ft-shirt%2Fbaju%201.png?alt=media&token=9239bc3f-e07b-4eb6-91f6-907ac381caae",
                category = "Bottoms",
                stock = 70,
                rating = 4.6,
                reviewCount = 1120
            )
        )
    }
    
    suspend fun clearAllProducts(): Result<String> {
        return try {
            val snapshot = firestore.collection("products").get().await()
            snapshot.documents.forEach { doc ->
                doc.reference.delete().await()
            }
            Result.success("All products cleared")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
