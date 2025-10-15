// ============================================
// 4. RecentScansAdapter.kt - RecyclerView Adapter
// ============================================
package com.agrisense.app.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.agrisense.app.databinding.ItemRecentScanBinding
import com.agrisense.app.models.RecentScan

class RecentScansAdapter(
    private val onItemClick: (RecentScan) -> Unit
) : ListAdapter<RecentScan, RecentScansAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRecentScanBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(
        private val binding: ItemRecentScanBinding,
        private val onItemClick: (RecentScan) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(scan: RecentScan) {
            binding.apply {
                tvDiseaseName.text = scan.diseaseName
                tvScanDetails.text = "${scan.date} • ${scan.damage}"
                tvLeafIcon.text = scan.icon

                root.setOnClickListener { onItemClick(scan) }
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<RecentScan>() {
        override fun areItemsTheSame(oldItem: RecentScan, newItem: RecentScan) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: RecentScan, newItem: RecentScan) =
            oldItem == newItem
    }
}