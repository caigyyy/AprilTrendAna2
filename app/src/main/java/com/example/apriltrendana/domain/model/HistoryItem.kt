package com.example.apriltrendana.domain.model

data class HistoryItem(
    val id: String,
    val title: String,
    val sourceUrl: String,
    val platformKey: String,
    val analyzedAt: Long,
    val positiveCount: Int,
    val neutralCount: Int,
    val negativeCount: Int,
    val insightSnippet: String,
)
