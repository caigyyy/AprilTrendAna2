package com.example.apriltrendana.domain.repository

import com.example.apriltrendana.domain.model.AnalysisResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface AnalysisRepository {
    val currentAnalysis: StateFlow<AnalysisResult?>

    fun analyze(url: String): Flow<AnalysisProgress>

    fun clearCurrentAnalysis()
}
