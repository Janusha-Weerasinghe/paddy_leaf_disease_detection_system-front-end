// ============================================
// 12. Data Models
// ============================================
package com.agrisense.app.models

data class RecentScan(
    val id: Int,
    val diseaseName: String,
    val date: String,
    val damage: String,
    val icon: String
)