package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.repository.AnalysisProgress
import com.example.apriltrendana.domain.repository.AnalysisRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AnalyseChecklist(
    val receivingComplete: Boolean = false,
    val cleaningComplete: Boolean = false,
    val classifyingComplete: Boolean = false,
)

data class AnalyseUiState(
    val url: String = "",
    val urlError: String? = null,
    val checklist: AnalyseChecklist = AnalyseChecklist(),
    val isAnalyzing: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface AnalyseNavigationEvent {
    data object Results : AnalyseNavigationEvent
    data object InvalidUrl : AnalyseNavigationEvent
}

class AnalyseViewModel(
    private val analysisRepository: AnalysisRepository,
) : ViewModel() {

    private val _ui = MutableStateFlow(AnalyseUiState())
    val ui: StateFlow<AnalyseUiState> = _ui.asStateFlow()

    private val _events = MutableSharedFlow<AnalyseNavigationEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<AnalyseNavigationEvent> = _events.asSharedFlow()

    fun onUrlChange(value: String) {
        _ui.update {
            it.copy(url = value, urlError = null, errorMessage = null)
        }
    }

    fun startAnalysis() {
        val url = _ui.value.url.trim()
        if (url.isBlank()) {
            _ui.update { it.copy(urlError = "Paste a social post link to get started.") }
            return
        }

        viewModelScope.launch {
            _ui.update {
                it.copy(
                    isAnalyzing = true,
                    errorMessage = null,
                    urlError = null,
                    checklist = AnalyseChecklist(),
                )
            }

            analysisRepository.analyze(url).collect { progress ->
                when (progress) {
                    is AnalysisProgress.StageUpdate -> {
                        _ui.update {
                            it.copy(
                                checklist = AnalyseChecklist(
                                    receivingComplete = progress.receivingComplete,
                                    cleaningComplete = progress.cleaningComplete,
                                    classifyingComplete = progress.classifyingComplete,
                                ),
                            )
                        }
                    }

                    AnalysisProgress.InvalidUrl -> {
                        _ui.update {
                            it.copy(
                                isAnalyzing = false,
                                checklist = AnalyseChecklist(),
                            )
                        }
                        _events.tryEmit(AnalyseNavigationEvent.InvalidUrl)
                    }

                    is AnalysisProgress.Failure -> {
                        _ui.update {
                            it.copy(
                                isAnalyzing = false,
                                errorMessage = progress.message,
                                checklist = AnalyseChecklist(),
                            )
                        }
                    }

                    is AnalysisProgress.Success -> {
                        _ui.update {
                            it.copy(
                                isAnalyzing = false,
                                checklist = AnalyseChecklist(
                                    receivingComplete = true,
                                    cleaningComplete = true,
                                    classifyingComplete = true,
                                ),
                            )
                        }
                        _events.tryEmit(AnalyseNavigationEvent.Results)
                    }
                }
            }
        }
    }

    fun resetProgressForRetry() {
        _ui.update {
            it.copy(
                checklist = AnalyseChecklist(),
                isAnalyzing = false,
                errorMessage = null,
            )
        }
    }
}
