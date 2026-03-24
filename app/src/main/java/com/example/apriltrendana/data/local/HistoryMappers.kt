package com.example.apriltrendana.data.local

import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.domain.model.HistoryItem

internal fun HistoryEntity.toDomain() = HistoryItem(
    id = id,
    title = title,
    sourceUrl = sourceUrl,
    platformKey = platformKey,
    analyzedAt = analyzedAt,
    positiveCount = positiveCount,
    neutralCount = neutralCount,
    negativeCount = negativeCount,
    insightSnippet = insightSnippet,
)

internal fun AnalysisResult.toEntity(sourceUrl: String, platformKey: String) = HistoryEntity(
    id = id,
    title = campaignTitle,
    sourceUrl = sourceUrl,
    platformKey = platformKey,
    analyzedAt = analyzedAt,
    positiveCount = positiveCount,
    neutralCount = neutralCount,
    negativeCount = negativeCount,
    insightSnippet = highlightedInsight,
)
