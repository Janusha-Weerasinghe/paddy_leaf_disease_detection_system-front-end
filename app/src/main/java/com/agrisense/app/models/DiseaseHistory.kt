// ============================================
// 12. Data Models
// ============================================
package com.agrisense.app.models


data class DiseaseHistory(
    val id: Int,
    val name: String,
    val damage: String,
    val severity: String,
    val icon: String
)

