package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.model.HistoryItem
import com.example.apriltrendana.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HistoryViewModel(
    historyRepository: HistoryRepository,
) : ViewModel() {

    val history: StateFlow<List<HistoryItem>> =
        historyRepository.observeHistory()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
