package com.university.dropp.utils

import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.university.dropp.R

object ImageLoader {
    
    fun loadProductImage(context: Context, imageUrl: String, imageView: ImageView) {
        when {
            // Local drawable resource
            imageUrl.startsWith("drawable://") -> {
                val drawableName = imageUrl.removePrefix("drawable://")
                val resourceId = context.resources.getIdentifier(
                    drawableName,
                    "drawable",
                    context.packageName
                )
                
                if (resourceId != 0) {
                    Glide.with(context)
                        .load(resourceId)
                        .placeholder(R.color.gray_light)
                        .error(R.color.gray_light)
                        .centerCrop()
                        .into(imageView)
                } else {
                    // Fallback to placeholder if drawable not found
                    imageView.setBackgroundColor(context.getColor(R.color.gray_light))
                }
            }
            // Online URL (http/https)
            else -> {
                Glide.with(context)
                    .load(imageUrl)
                    .placeholder(R.color.gray_light)
                    .error(R.color.gray_light)
                    .centerCrop()
                    .into(imageView)
            }
        }
    }
}
