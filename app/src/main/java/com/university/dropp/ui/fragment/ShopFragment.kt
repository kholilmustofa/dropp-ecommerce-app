package com.university.dropp.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.university.dropp.R
import com.university.dropp.databinding.FragmentShopBinding
import com.university.dropp.ui.activity.ProductDetailActivity
import com.university.dropp.ui.adapter.ShopProductAdapter
import com.university.dropp.ui.viewmodel.ProductViewModel
import com.university.dropp.ui.viewmodel.FavoriteViewModel

class ShopFragment : Fragment() {

    private var _binding: FragmentShopBinding? = null
    private val binding get() = _binding!!

    private val productViewModel: ProductViewModel by viewModels()
    private val favoriteViewModel: FavoriteViewModel by viewModels()
    private lateinit var productAdapter: ShopProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShopBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupObservers()
        setupCategoryChips()
        
        productViewModel.loadProducts()
        favoriteViewModel.loadFavorites()
    }

    private fun setupRecyclerView() {
        productAdapter = ShopProductAdapter(
            onProductClick = { product ->
                val intent = Intent(requireContext(), ProductDetailActivity::class.java)
                intent.putExtra("PRODUCT_ID", product.id)
                startActivity(intent)
            },
            onFavoriteClick = { product ->
                favoriteViewModel.toggleFavorite(product.id)
            }
        )

        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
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

        // Observe favorites to update UI
        favoriteViewModel.favorites.observe(viewLifecycleOwner) { favorites ->
            val favoriteIds = favorites.map { it.productId }.toSet()
            productAdapter.updateFavorites(favoriteIds)
        }

        favoriteViewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupCategoryChips() {
        binding.chipGroupCategories.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                when (checkedIds[0]) {
                    R.id.chipAll -> {
                        productViewModel.filterByCategory("All")
                    }
                    R.id.chipTShirts -> {
                        productViewModel.filterByCategory("T-Shirts")
                    }
                    R.id.chipHoodies -> {
                        productViewModel.filterByCategory("Hoodies")
                    }
                    R.id.chipBottoms -> {
                        productViewModel.filterByCategory("Bottoms")
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        favoriteViewModel.loadFavorites()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
