package com.university.dropp.ui.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.university.dropp.data.model.OrderItem
import com.university.dropp.databinding.ActivityCheckoutBinding
import com.university.dropp.ui.viewmodel.CheckoutViewModel

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private val viewModel: CheckoutViewModel by viewModels()
    private lateinit var orderItems: List<OrderItem>
    private var totalPrice: Double = 0.0
    private val deliveryFee = 5.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get order items from intent
        orderItems = intent.getParcelableArrayListExtra<OrderItem>("ORDER_ITEMS") ?: emptyList()
        totalPrice = intent.getDoubleExtra("TOTAL_PRICE", 0.0)

        setupUI()
        setupObservers()
        setupClickListeners()
    }

    private fun setupUI() {
        // Set delivery details (hardcoded for MVP)
        binding.tvDeliveryAddress.text = "123 Los Altos, Los Angeles, CA 90001"
        binding.tvDeliveryMethod.text = "Standard Delivery"

        // Set order summary
        binding.tvSubtotal.text = "$${totalPrice.toInt()} USD"
        binding.tvDeliveryFee.text = "$${deliveryFee.toInt()} USD"
        binding.tvTotalPrice.text = "$${(totalPrice + deliveryFee).toInt()} USD"
    }

    private fun setupObservers() {
        viewModel.loading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.btnPlaceOrder.isEnabled = !isLoading
        }

        viewModel.error.observe(this) { error ->
            error?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.orderSuccess.observe(this) { orderId ->
            orderId?.let {
                showOrderSuccessDialog()
            }
        }
    }

    private fun setupClickListeners() {
        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnPlaceOrder.setOnClickListener {
            placeOrder()
        }
    }

    private fun placeOrder() {
        val deliveryAddress = binding.tvDeliveryAddress.text.toString()
        val deliveryMethod = binding.tvDeliveryMethod.text.toString()
        val finalTotal = totalPrice + deliveryFee

        viewModel.placeOrder(
            items = orderItems,
            totalPrice = finalTotal,
            deliveryAddress = deliveryAddress,
            deliveryMethod = deliveryMethod
        )
    }

    private fun showOrderSuccessDialog() {
        AlertDialog.Builder(this)
            .setTitle("Order Placed!")
            .setMessage("Your order has been placed successfully.")
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                viewModel.resetOrderSuccess()
                // Go back to home
                finish()
            }
            .setCancelable(false)
            .show()
    }
}
