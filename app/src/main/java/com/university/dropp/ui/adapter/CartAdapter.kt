package com.university.dropp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.university.dropp.R
import com.university.dropp.data.model.CartItem
import com.university.dropp.databinding.ItemCartBinding

class CartAdapter(
    private val onQuantityChanged: (CartItem, Int) -> Unit,
    private val onRemoveClick: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    private val cartItems = mutableListOf<CartItem>()

    fun submitList(newItems: List<CartItem>) {
        cartItems.clear()
        cartItems.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position])
    }

    override fun getItemCount() = cartItems.size

    inner class CartViewHolder(
        private val binding: ItemCartBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(cartItem: CartItem) {
            val product = cartItem.product ?: return

            // Set product info
            binding.tvProductName.text = product.name
            binding.tvProductDescription.text = product.description
            binding.tvProductPrice.text = "$${product.price.toInt()} USD"
            binding.tvQuantity.text = cartItem.quantity.toString()

            // Load product image
            Glide.with(binding.root.context)
                .load(product.imageUrl)
                .placeholder(R.color.gray_light)
                .error(R.color.gray_light)
                .centerCrop()
                .into(binding.ivProduct)

            // Decrease quantity
            binding.btnDecrease.setOnClickListener {
                if (cartItem.quantity > 1) {
                    onQuantityChanged(cartItem, cartItem.quantity - 1)
                } else {
                    // Remove item if quantity becomes 0
                    onRemoveClick(cartItem)
                }
            }

            // Increase quantity
            binding.btnIncrease.setOnClickListener {
                onQuantityChanged(cartItem, cartItem.quantity + 1)
            }
        }
    }
}
