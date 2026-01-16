package com.university.dropp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.university.dropp.R
import com.university.dropp.data.model.Product
import com.university.dropp.databinding.ItemProductShopBinding

class ShopProductAdapter(
    private val onProductClick: (Product) -> Unit,
    private val onFavoriteClick: (Product) -> Unit
) : RecyclerView.Adapter<ShopProductAdapter.ProductViewHolder>() {

    private val products = mutableListOf<Product>()
    private val favoriteProductIds = mutableSetOf<String>()

    fun submitList(newProducts: List<Product>) {
        products.clear()
        products.addAll(newProducts)
        notifyDataSetChanged()
    }

    fun updateFavorites(favoriteIds: Set<String>) {
        favoriteProductIds.clear()
        favoriteProductIds.addAll(favoriteIds)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductShopBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount() = products.size

    inner class ProductViewHolder(
        private val binding: ItemProductShopBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {
            binding.tvProductName.text = product.name
            binding.tvProductDescription.text = product.description
            binding.tvProductPrice.text = "$${product.price.toInt()} USD"

            // Load product image
            Glide.with(binding.root.context)
                .load(product.imageUrl)
                .placeholder(R.color.gray_light)
                .error(R.color.gray_light)
                .centerCrop()
                .into(binding.ivProduct)

            // Update favorite icon
            val isFavorite = favoriteProductIds.contains(product.id)
            if (isFavorite) {
                binding.ivFavorite.setImageResource(R.drawable.ic_favorite)
                binding.ivFavorite.setColorFilter(
                    binding.root.context.getColor(R.color.black)
                )
            } else {
                binding.ivFavorite.setImageResource(R.drawable.ic_favorite_border)
                binding.ivFavorite.setColorFilter(
                    binding.root.context.getColor(R.color.black)
                )
            }

            // Product click
            binding.root.setOnClickListener {
                onProductClick(product)
            }

            // Favorite click
            binding.ivFavorite.setOnClickListener {
                onFavoriteClick(product)
            }
        }
    }
}
