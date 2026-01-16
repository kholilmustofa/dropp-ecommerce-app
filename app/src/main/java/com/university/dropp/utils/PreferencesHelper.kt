package com.university.dropp.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesHelper(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(
        "dropp_prefs",
        Context.MODE_PRIVATE
    )

    companion object {
        private const val KEY_PRODUCTS_SEEDED = "products_seeded"
    }

    fun isProductsSeeded(): Boolean {
        return prefs.getBoolean(KEY_PRODUCTS_SEEDED, false)
    }

    fun setProductsSeeded(seeded: Boolean) {
        prefs.edit().putBoolean(KEY_PRODUCTS_SEEDED, seeded).apply()
    }

    // Add this method to force re-seed
    fun resetProductsSeeded() {
        prefs.edit().putBoolean(KEY_PRODUCTS_SEEDED, false).apply()
    }
}
