package com.example.apriltrendana.domain.repository

import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.domain.model.HistoryItem
import kotlinx.coroutines.flow.Flow

interface HistoryRepository {
    fun observeHistory(): Flow<List<HistoryItem>>

    suspend fun appendFromAnalysis(result: AnalysisResult, sourceUrl: String)
}
