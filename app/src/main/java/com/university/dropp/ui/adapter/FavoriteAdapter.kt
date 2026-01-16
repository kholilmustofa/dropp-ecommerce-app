package com.university.dropp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.university.dropp.R
import com.university.dropp.data.model.FavoriteItem
import com.university.dropp.databinding.ItemFavoriteGridBinding

class FavoriteAdapter(
    private val onItemClick: (FavoriteItem) -> Unit,
    private val onRemoveClick: (FavoriteItem) -> Unit
) : ListAdapter<FavoriteItem, FavoriteAdapter.FavoriteViewHolder>(FavoriteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemFavoriteGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class FavoriteViewHolder(
        private val binding: ItemFavoriteGridBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(favoriteItem: FavoriteItem) {
            favoriteItem.product?.let { product ->
                binding.tvProductName.text = product.name
                binding.tvProductDescription.text = product.description
                binding.tvProductPrice.text = "$${product.price.toInt()} USD"

                Glide.with(binding.root.context)
                    .load(product.imageUrl)
                    .placeholder(R.color.gray_light)
                    .centerCrop()
                    .into(binding.ivProductImage)

                binding.root.setOnClickListener {
                    onItemClick(favoriteItem)
                }

                binding.ivFavorite.setOnClickListener {
                    onRemoveClick(favoriteItem)
                }
            }
        }
    }

    class FavoriteDiffCallback : DiffUtil.ItemCallback<FavoriteItem>() {
        override fun areItemsTheSame(oldItem: FavoriteItem, newItem: FavoriteItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FavoriteItem, newItem: FavoriteItem): Boolean {
            return oldItem == newItem
        }
    }
}
