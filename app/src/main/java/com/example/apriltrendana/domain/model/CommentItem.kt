package com.example.apriltrendana.domain.model

data class CommentItem(
    val id: String,
    val text: String,
    val sentiment: SentimentLabel,
)
