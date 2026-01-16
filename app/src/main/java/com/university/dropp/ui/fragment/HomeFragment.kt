package com.university.dropp.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.university.dropp.databinding.FragmentHomeBinding
import com.university.dropp.ui.activity.MainActivity
import com.university.dropp.ui.activity.ProductDetailActivity
import com.university.dropp.ui.adapter.HomeProductAdapter
import com.university.dropp.ui.viewmodel.ProductViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val productViewModel: ProductViewModel by viewModels()
    private lateinit var productAdapter: HomeProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupObservers()
        setupClickListeners()

        productViewModel.loadProducts()
    }

    private fun setupClickListeners() {
        // Notification bell click
        binding.ivNotification.setOnClickListener {
            val intent = Intent(requireContext(), com.university.dropp.ui.activity.NotificationActivity::class.java)
            startActivity(intent)
        }

        // See All click - navigate to Shop tab
        binding.tvSeeAll.setOnClickListener {
            (requireActivity() as? MainActivity)?.let { activity ->
                activity.findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                    com.university.dropp.R.id.bottomNavigation
                )?.selectedItemId = com.university.dropp.R.id.navigation_shop
            }
        }
    }

    private fun setupRecyclerView() {
        productAdapter = HomeProductAdapter { product ->
            val intent = Intent(requireContext(), ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", product.id)
            startActivity(intent)
        }

        binding.rvProducts.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = productAdapter
        }
    }

    private fun setupObservers() {
        productViewModel.products.observe(viewLifecycleOwner) { products ->
            productAdapter.submitList(products)
        }

        productViewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
