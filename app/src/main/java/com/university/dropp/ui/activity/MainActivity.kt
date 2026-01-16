package com.university.dropp.ui.activity

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.university.dropp.R
import com.university.dropp.data.seeder.ProductSeeder
import com.university.dropp.databinding.ActivityMainBinding
import com.university.dropp.ui.fragment.CartFragment
import com.university.dropp.ui.fragment.FavoritesFragment
import com.university.dropp.ui.fragment.HomeFragment
import com.university.dropp.ui.fragment.ProfileFragment
import com.university.dropp.ui.fragment.ShopFragment
import com.university.dropp.utils.PreferencesHelper
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefsHelper: PreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefsHelper = PreferencesHelper(this)

        // Auto-seed products on first launch
        autoSeedProducts()

        // Load Home fragment by default
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        setupBottomNavigation()
    }

    private fun autoSeedProducts() {
        // Check if products have already been seeded
        if (!prefsHelper.isProductsSeeded()) {
            lifecycleScope.launch {
                try {
                    Log.d("MainActivity", "Auto-seeding products...")
                    ProductSeeder.seedProducts()
                    prefsHelper.setProductsSeeded(true)
                    Log.d("MainActivity", "Products seeded successfully")
                } catch (e: Exception) {
                    Log.e("MainActivity", "Error seeding products: ${e.message}")
                }
            }
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.navigation_shop -> {
                    loadFragment(ShopFragment())
                    true
                }
                R.id.navigation_favorites -> {
                    loadFragment(FavoritesFragment())
                    true
                }
                R.id.navigation_cart -> {
                    loadFragment(CartFragment())
                    true
                }
                R.id.navigation_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }

    fun navigateToProfile() {
        binding.bottomNavigation.selectedItemId = R.id.navigation_profile
    }
}