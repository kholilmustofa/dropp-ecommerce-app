package com.university.dropp.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.firebase.auth.FirebaseAuth
import com.university.dropp.databinding.FragmentProfileBinding
import com.university.dropp.ui.activity.LoginActivity
import com.university.dropp.ui.activity.MainActivity
import com.university.dropp.ui.viewmodel.ProfileViewModel

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ProfileViewModel by viewModels()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupObservers()
        setupClickListeners()
        
        viewModel.loadUserData()
    }

    private fun setupObservers() {
        viewModel.user.observe(viewLifecycleOwner) { user ->
            user?.let {
                binding.tvUserName.text = it.name
                // TODO: Add location field to User model
                binding.tvUserLocation.text = "Los Angeles"
            }
        }

        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    private fun setupClickListeners() {
        binding.btnEditProfile.setOnClickListener {
            Toast.makeText(requireContext(), "Edit Profile", Toast.LENGTH_SHORT).show()
        }

        binding.btnOrders.setOnClickListener {
            Toast.makeText(requireContext(), "Orders", Toast.LENGTH_SHORT).show()
        }

        binding.btnFavorites.setOnClickListener {
            // Navigate to Favorites tab
            (requireActivity() as? MainActivity)?.let { activity ->
                activity.findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                    com.university.dropp.R.id.bottomNavigation
                )?.selectedItemId = com.university.dropp.R.id.navigation_favorites
            }
        }

        binding.btnSettings.setOnClickListener {
            Toast.makeText(requireContext(), "Settings", Toast.LENGTH_SHORT).show()
        }

        binding.btnHelpCenter.setOnClickListener {
            Toast.makeText(requireContext(), "Help Center", Toast.LENGTH_SHORT).show()
        }

        binding.btnPaymentMethods.setOnClickListener {
            Toast.makeText(requireContext(), "Payment Methods", Toast.LENGTH_SHORT).show()
        }

        binding.btnAddresses.setOnClickListener {
            Toast.makeText(requireContext(), "Addresses", Toast.LENGTH_SHORT).show()
        }

        binding.btnLogout.setOnClickListener {
            auth.signOut()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
