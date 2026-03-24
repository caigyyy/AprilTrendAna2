package com.example.apriltrendana.domain.repository

import com.example.apriltrendana.domain.model.AnalysisResult

sealed interface AnalysisProgress {
    data class StageUpdate(
        val receivingComplete: Boolean,
        val cleaningComplete: Boolean,
        val classifyingComplete: Boolean,
    ) : AnalysisProgress

    data class Success(val result: AnalysisResult) : AnalysisProgress
    data object InvalidUrl : AnalysisProgress
    data class Failure(val message: String) : AnalysisProgress
}
