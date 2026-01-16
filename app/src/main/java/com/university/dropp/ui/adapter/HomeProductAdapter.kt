package com.university.dropp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.university.dropp.R
import com.university.dropp.data.model.Product
import com.university.dropp.databinding.ItemProductHomeBinding

class HomeProductAdapter(
    private val onProductClick: (Product) -> Unit
) : RecyclerView.Adapter<HomeProductAdapter.ProductViewHolder>() {

    private val products = mutableListOf<Product>()

    fun submitList(newProducts: List<Product>) {
        products.clear()
        products.addAll(newProducts)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductHomeBinding.inflate(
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
        private val binding: ItemProductHomeBinding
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

            // Product click
            binding.root.setOnClickListener {
                onProductClick(product)
            }
        }
    }
}
