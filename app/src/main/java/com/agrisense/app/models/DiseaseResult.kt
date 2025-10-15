// ============================================
// 12. Data Models
// ============================================
package com.agrisense.app.modelsdata
class DiseaseResult(
    val id: Int,
    val name: String,
    val confidence: Int,
    val damage: Int,
    val severity: String,
    val recommendations: List<String>,
    val imageUri: String?
)