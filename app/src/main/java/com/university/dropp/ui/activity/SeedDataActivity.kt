package com.university.dropp.ui.activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.university.dropp.databinding.ActivitySeedDataBinding
import com.university.dropp.data.seeder.ProductSeeder
import kotlinx.coroutines.launch

class SeedDataActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySeedDataBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeedDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnSeedProducts.setOnClickListener {
            seedProducts()
        }

        binding.btnClearProducts.setOnClickListener {
            clearProducts()
        }

        binding.btnClose.setOnClickListener {
            finish()
        }
    }

    private fun seedProducts() {
        binding.btnSeedProducts.isEnabled = false
        binding.tvStatus.text = "Seeding products..."

        lifecycleScope.launch {
            val result = ProductSeeder.seedProducts()
            result.onSuccess { message ->
                binding.tvStatus.text = "✅ $message"
                Toast.makeText(this@SeedDataActivity, message, Toast.LENGTH_SHORT).show()
            }.onFailure { error ->
                binding.tvStatus.text = "❌ Error: ${error.message}"
                Toast.makeText(this@SeedDataActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
            binding.btnSeedProducts.isEnabled = true
        }
    }

    private fun clearProducts() {
        binding.btnClearProducts.isEnabled = false
        binding.tvStatus.text = "Clearing products..."

        lifecycleScope.launch {
            val result = ProductSeeder.clearAllProducts()
            result.onSuccess { message ->
                binding.tvStatus.text = "✅ $message"
                Toast.makeText(this@SeedDataActivity, message, Toast.LENGTH_SHORT).show()
            }.onFailure { error ->
                binding.tvStatus.text = "❌ Error: ${error.message}"
                Toast.makeText(this@SeedDataActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
            binding.btnClearProducts.isEnabled = true
        }
    }
}
