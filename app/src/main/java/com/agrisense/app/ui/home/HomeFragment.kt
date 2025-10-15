// ============================================
// 3. HomeFragment.kt - Home Screen
// ============================================
package com.agrisense.app.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentHomeBinding
import com.agrisense.app.models.RecentScan

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var recentScansAdapter: RecentScansAdapter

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
        setupClickListeners()
        loadRecentScans()
    }

    private fun setupRecyclerView() {
        recentScansAdapter = RecentScansAdapter { scan ->
            // Navigate to results
            val action = HomeFragmentDirections.actionHomeToResults(scan.id)
            findNavController().navigate(action)
        }

        binding.rvRecentScans.apply {
            adapter = recentScansAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupClickListeners() {
        binding.cardScanLeaf.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_imagePreview)
        }

        binding.cardHistory.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_history)
        }

        binding.tvViewAll.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_history)
        }
    }

    private fun loadRecentScans() {
        val recentScans = listOf(
            RecentScan(1, "Early Blight", "2 days ago", "45% damage", "🍃"),
            RecentScan(2, "Brown Spot", "5 days ago", "30% damage", "🍃")
        )
        recentScansAdapter.submitList(recentScans)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
