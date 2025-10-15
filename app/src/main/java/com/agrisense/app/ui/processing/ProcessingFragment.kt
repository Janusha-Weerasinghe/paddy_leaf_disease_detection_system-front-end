// ============================================
// 6. ProcessingFragment.kt - Processing Screen
// ============================================
package com.agrisense.app.ui.processing

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentProcessingBinding

class ProcessingFragment : Fragment() {
    private var _binding: FragmentProcessingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProcessingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Simulate AI processing
        binding.root.postDelayed({
            findNavController().navigate(R.id.action_processing_to_results)
        }, 3000)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}