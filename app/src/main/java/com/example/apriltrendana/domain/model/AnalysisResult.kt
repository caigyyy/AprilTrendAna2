package com.example.apriltrendana.domain.model

data class AnalysisResult(
    val id: String,
    val sourceUrl: String,
    val campaignTitle: String,
    val comments: List<CommentItem>,
    val positiveCount: Int,
    val neutralCount: Int,
    val negativeCount: Int,
    val topWords: List<WordCount>,
    val highlightedInsight: String,
    val analyzedAt: Long,
) {
    val totalComments: Int
        get() = positiveCount + neutralCount + negativeCount
}
