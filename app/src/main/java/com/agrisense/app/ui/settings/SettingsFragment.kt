// ============================================
// 11. SettingsFragment.kt - Settings Screen
// ============================================
package com.agrisense.app.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.cardLanguage.setOnClickListener {
            // Show language selection dialog
        }

        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            // Handle notification preference
        }

        binding.cardAbout.setOnClickListener {
            // Show about dialog
        }

        binding.btnInstructions.setOnClickListener {
            findNavController().navigate(R.id.action_settings_to_instructions)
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