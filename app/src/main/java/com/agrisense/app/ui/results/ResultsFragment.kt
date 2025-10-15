// ============================================
// 7. ResultsFragment.kt - Results Screen
// ============================================
package com.agrisense.app.ui.results

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentResultsBinding

class ResultsFragment : Fragment() {
    private var _binding: FragmentResultsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupResults()
        setupClickListeners()
    }

    private fun setupResults() {
        binding.apply {
            tvDiseaseName.text = "Early Blight"
            tvConfidence.text = "(92% confident)"
            tvDamagePercent.text = "45%"
            progressDamage.progress = 45
        }
    }

    private fun setupClickListeners() {
        binding.btnUploadAnother.setOnClickListener {
            findNavController().navigate(R.id.action_results_to_preview)
        }

        binding.btnSaveShare.setOnClickListener {
            // Implement share functionality
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
