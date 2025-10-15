// ============================================
// 8. HistoryFragment.kt - History Screen
// ============================================
package com.agrisense.app.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentHistoryBinding
import com.agrisense.app.models.DiseaseHistory

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClickListeners()
        loadHistory()
    }

    private fun setupRecyclerView() {
        historyAdapter = HistoryAdapter(
            onItemClick = { disease ->
                val action = HistoryFragmentDirections.actionHistoryToResults(disease.id)
                findNavController().navigate(action)
            },
            onViewClick = { disease ->
                val action = HistoryFragmentDirections.actionHistoryToResults(disease.id)
                findNavController().navigate(action)
            },
            onShareClick = { disease ->
                // Implement share functionality
            }
        )

        binding.rvHistory.apply {
            adapter = historyAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupClickListeners() {
        binding.fab.setOnClickListener {
            findNavController().navigate(R.id.action_history_to_preview)
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun loadHistory() {
        val historyList = listOf(
            DiseaseHistory(1, "Bacterial Blight", "45%", "Moderate", "🍃"),
            DiseaseHistory(2, "Brown Spot", "30%", "Mild", "🍃"),
            DiseaseHistory(3, "Blast Disease", "70%", "Severe", "🍃"),
            DiseaseHistory(4, "Sheath Blight", "25%", "Mild", "🍃"),
            DiseaseHistory(5, "Tungro Virus", "60%", "Moderate", "🍃"),
            DiseaseHistory(6, "Leaf Streak", "50%", "Moderate", "🍃")
        )
        historyAdapter.submitList(historyList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
