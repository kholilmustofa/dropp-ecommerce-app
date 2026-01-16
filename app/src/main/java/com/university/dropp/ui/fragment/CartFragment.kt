package com.university.dropp.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.university.dropp.data.model.OrderItem
import com.university.dropp.databinding.FragmentCartBinding
import com.university.dropp.ui.activity.CheckoutActivity
import com.university.dropp.ui.adapter.CartAdapter
import com.university.dropp.ui.viewmodel.CartViewModel

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        setupClickListeners()
        
        viewModel.loadCart()
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onQuantityChanged = { cartItem, newQuantity ->
                viewModel.updateQuantity(cartItem.id, newQuantity)
            },
            onRemoveClick = { cartItem ->
                viewModel.removeFromCart(cartItem.id)
            }
        )

        binding.rvCartItems.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cartAdapter
        }
    }

    private fun setupObservers() {
        viewModel.cartItems.observe(viewLifecycleOwner) { cartItems ->
            cartAdapter.submitList(cartItems)
            
            // Update item count
            binding.tvItemCount.text = "${cartItems.size} items"
            
            // Show/hide empty state
            if (cartItems.isEmpty()) {
                binding.emptyState.visibility = View.VISIBLE
                binding.rvCartItems.visibility = View.GONE
                binding.btnCheckout.visibility = View.GONE
            } else {
                binding.emptyState.visibility = View.GONE
                binding.rvCartItems.visibility = View.VISIBLE
                binding.btnCheckout.visibility = View.VISIBLE
            }
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnCheckout.setOnClickListener {
            val cartItems = viewModel.cartItems.value ?: emptyList()
            val totalPrice = viewModel.totalPrice.value ?: 0.0
            
            if (cartItems.isNotEmpty()) {
                val intent = Intent(requireContext(), CheckoutActivity::class.java)
                
                val orderItems = ArrayList(cartItems.mapNotNull { cartItem ->
                    cartItem.product?.let { product ->
                        OrderItem(
                            productId = product.id,
                            productName = product.name,
                            productPrice = product.price,
                            productImageUrl = product.imageUrl,
                            quantity = cartItem.quantity
                        )
                    }
                })
                
                intent.putParcelableArrayListExtra("ORDER_ITEMS", orderItems)
                intent.putExtra("TOTAL_PRICE", totalPrice)
                startActivity(intent)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadCart()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
