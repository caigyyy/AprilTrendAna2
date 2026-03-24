package com.example.apriltrendana.data.repository

import com.example.apriltrendana.data.mock.CampaignTitleResolver
import com.example.apriltrendana.data.mock.MockCommentProvider
import com.example.apriltrendana.data.mock.WordFrequencyAnalyzer
import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.domain.model.SentimentLabel
import com.example.apriltrendana.domain.repository.AnalysisProgress
import com.example.apriltrendana.domain.repository.AnalysisRepository
import com.example.apriltrendana.domain.repository.HistoryRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

class AnalysisRepositoryImpl(
    private val historyRepository: HistoryRepository,
) : AnalysisRepository {

    private val _currentAnalysis = MutableStateFlow<AnalysisResult?>(null)
    override val currentAnalysis: StateFlow<AnalysisResult?> = _currentAnalysis.asStateFlow()

    override fun analyze(url: String): Flow<AnalysisProgress> = flow {
        val trimmed = url.trim()
        if (!isSupportedPostUrl(trimmed)) {
            emit(AnalysisProgress.InvalidUrl)
            return@flow
        }

        emit(
            AnalysisProgress.StageUpdate(
                receivingComplete = false,
                cleaningComplete = false,
                classifyingComplete = false,
            ),
        )
        delay(600)
        emit(
            AnalysisProgress.StageUpdate(
                receivingComplete = true,
                cleaningComplete = false,
                classifyingComplete = false,
            ),
        )
        delay(600)
        emit(
            AnalysisProgress.StageUpdate(
                receivingComplete = true,
                cleaningComplete = true,
                classifyingComplete = false,
            ),
        )
        delay(600)
        emit(
            AnalysisProgress.StageUpdate(
                receivingComplete = true,
                cleaningComplete = true,
                classifyingComplete = true,
            ),
        )

        val comments = MockCommentProvider.defaultComments()
        val positive = comments.count { it.sentiment == SentimentLabel.POSITIVE }
        val neutral = comments.count { it.sentiment == SentimentLabel.NEUTRAL }
        val negative = comments.count { it.sentiment == SentimentLabel.NEGATIVE }
        val topWords = WordFrequencyAnalyzer.topWords(comments.map { it.text })
        val insight = WordFrequencyAnalyzer.insightSentence(topWords.firstOrNull())
        val title = CampaignTitleResolver.fromUrl(trimmed)

        val result = AnalysisResult(
            id = UUID.randomUUID().toString(),
            sourceUrl = trimmed,
            campaignTitle = title,
            comments = comments,
            positiveCount = positive,
            neutralCount = neutral,
            negativeCount = negative,
            topWords = topWords,
            highlightedInsight = insight,
            analyzedAt = System.currentTimeMillis(),
        )

        _currentAnalysis.value = result
        historyRepository.appendFromAnalysis(result, trimmed)
        emit(AnalysisProgress.Success(result))
    }

    override fun clearCurrentAnalysis() {
        _currentAnalysis.value = null
    }

    private fun isSupportedPostUrl(url: String): Boolean {
        if (url.isBlank()) return false
        val lower = url.lowercase()
        val markers = listOf("instagram", "facebook", "twitter", "x.com")
        return markers.any { lower.contains(it) }
    }
}
