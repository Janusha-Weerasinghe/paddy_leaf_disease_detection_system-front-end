// ============================================
// 5. ImagePreviewFragment.kt - Image Preview Screen
// ============================================
package com.agrisense.app.ui.preview

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.agrisense.app.R
import com.agrisense.app.databinding.FragmentImagePreviewBinding

class ImagePreviewFragment : Fragment() {
    private var _binding: FragmentImagePreviewBinding? = null
    private val binding get() = _binding!!
    private var selectedImageUri: Uri? = null

    private val takePicture = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            binding.ivLeafPreview.setImageURI(selectedImageUri)
            binding.ivLeafPreview.visibility = View.VISIBLE
            binding.tvPlaceholder.visibility = View.GONE
        }
    }

    private val pickImage = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            binding.ivLeafPreview.setImageURI(it)
            binding.ivLeafPreview.visibility = View.VISIBLE
            binding.tvPlaceholder.visibility = View.GONE
        }
    }

    private val requestPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            openCamera()
        } else {
            Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentImagePreviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnProceed.setOnClickListener {
            if (selectedImageUri != null) {
                navigateToProcessing()
            } else {
                Toast.makeText(requireContext(), "Please select an image first", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnRetake.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.imagePreviewCard.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.toolbar.setNavigationOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun openCamera() {
        // Implementation for camera
        pickImage.launch("image/*")
    }

    private fun navigateToProcessing() {
        binding.btnProceed.isEnabled = false
        binding.progressBar.visibility = View.VISIBLE

        // Simulate processing
        binding.root.postDelayed({
            findNavController().navigate(R.id.action_preview_to_processing)
        }, 1500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}