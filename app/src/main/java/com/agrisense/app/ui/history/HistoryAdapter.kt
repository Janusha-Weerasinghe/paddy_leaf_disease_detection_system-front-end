//// ============================================
//// 9. HistoryAdapter.kt - History Adapter
//// ============================================
//package com.agrisense.app.ui.history
//
//import android.view.LayoutInflater
//import android.view.ViewGroup
//import androidx.recyclerview.widget.DiffUtil
//import androidx.recyclerview.widget.ListAdapter
//import androidx.recyclerview.widget.RecyclerView
//import com.agrisense.app.databinding.ItemHistoryBinding
//import com.agrisense.app.models.DiseaseHistory
//
//class HistoryAdapter(
//    private val onItemClick: (DiseaseHistory) -> Unit,
//    private val onViewClick: (DiseaseHistory) -> Unit,
//    private val onShareClick: (DiseaseHistory) -> Unit
//) : ListAdapter<DiseaseHistory, HistoryAdapter.ViewHolder>(DiffCallback()) {
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
//        val binding = ItemHistoryBinding.inflate(
//            LayoutInflater.from(parent.context), parent, false
//        )
//        return ViewHolder(binding, onItemClick, onViewClick, onShareClick)
//    }
//
//    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        holder.bind(getItem(position))
//    }
//
//    class ViewHolder(
//        private val binding: ItemHistoryBinding,
//        private val onItemClick: (DiseaseHistory) -> Unit,
//        private val onViewClick: (DiseaseHistory) -> Unit,
//        private val onShareClick: (DiseaseHistory) -> Unit
//    ) : RecyclerView.ViewHolder(binding.root) {
//
////        fun bind(disease: DiseaseHistory) {
////            binding.apply {
////                tvDiseaseName.text = disease.name
////                tvDamageInfo.text = "● Damage: ${disease.damage} (${disease.severity})"
////                tvLeafIcon.text = disease.icon
////
////                root.setOnClickListener { onItemClick(disease) }
////                ivView.setOnClickListener { onViewClick(disease) }
////                ivShare.setOnClickListener { onShareClick(disease) }
////            }
////        }
//    }
//
//    class DiffCallback : DiffUtil.ItemCallback<DiseaseHistory>() {
//        override fun areItemsTheSame(oldItem: DiseaseHistory, newItem: DiseaseHistory) =
//            oldItem.id == newItem.id
//
//        override fun areContentsTheSame(oldItem: DiseaseHistory, newItem: DiseaseHistory) =
//            oldItem == newItem
//    }
//}