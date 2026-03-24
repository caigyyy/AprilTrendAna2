package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.domain.repository.AnalysisRepository
import kotlinx.coroutines.flow.StateFlow

class ResultsViewModel(
    analysisRepository: AnalysisRepository,
) : ViewModel() {
    val result: StateFlow<AnalysisResult?> = analysisRepository.currentAnalysis
}
