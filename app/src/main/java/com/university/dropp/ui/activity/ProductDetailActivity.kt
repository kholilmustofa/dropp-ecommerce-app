package com.university.dropp.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.university.dropp.R
import com.university.dropp.databinding.ActivityProductDetailBinding
import com.university.dropp.ui.viewmodel.ProductViewModel
import com.university.dropp.ui.viewmodel.FavoriteViewModel
import com.university.dropp.ui.viewmodel.CartViewModel

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val productViewModel: ProductViewModel by viewModels()
    private val favoriteViewModel: FavoriteViewModel by viewModels()
    private val cartViewModel: CartViewModel by viewModels()
    private var productId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        productId = intent.getStringExtra("PRODUCT_ID") ?: ""

        setupObservers()
        setupClickListeners()

        productViewModel.loadProduct(productId)
        favoriteViewModel.checkIsFavorite(productId)
    }

    private fun setupObservers() {
        productViewModel.product.observe(this) { product ->
            product?.let {
                binding.tvProductName.text = it.name
                binding.tvProductSubtitle.text = it.description
                binding.tvProductPrice.text = "$${it.price.toInt()} USD"
                binding.tvProductDescription.text = it.description
                
                // Format rating
                val stars = "★".repeat(it.rating.toInt()) + "☆".repeat(5 - it.rating.toInt())
                val reviewText = if (it.reviewCount >= 1000) {
                    "(${(it.reviewCount / 1000.0)}K)"
                } else {
                    "(${it.reviewCount})"
                }
                binding.tvRating.text = "$stars $reviewText"

                Glide.with(this)
                    .load(it.imageUrl)
                    .placeholder(R.color.gray_light)
                    .into(binding.ivProductImage)
            }
        }

        productViewModel.loading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        favoriteViewModel.isFavorite.observe(this) { isFavorite ->
            updateFavoriteIcon(isFavorite)
        }

        favoriteViewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }

        cartViewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.ivFavorite.setOnClickListener {
            favoriteViewModel.toggleFavorite(productId)
        }

        binding.btnSelectSize.setOnClickListener {
            // TODO: Show size selector dialog
            Toast.makeText(this, "Size selector coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.btnAddToBag.setOnClickListener {
            cartViewModel.addToCart(productId, 1)
            Toast.makeText(this, "Added to bag", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateFavoriteIcon(isFavorite: Boolean) {
        if (isFavorite) {
            binding.ivFavorite.setImageResource(R.drawable.ic_favorite)
            binding.ivFavorite.setColorFilter(resources.getColor(R.color.red, null))
        } else {
            binding.ivFavorite.setImageResource(R.drawable.ic_favorite_border)
            binding.ivFavorite.setColorFilter(resources.getColor(R.color.black, null))
        }
    }
}