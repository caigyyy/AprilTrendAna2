package com.example.apriltrendana.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "analysis_history")
data class HistoryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val sourceUrl: String,
    val platformKey: String,
    val analyzedAt: Long,
    val positiveCount: Int,
    val neutralCount: Int,
    val negativeCount: Int,
    val insightSnippet: String,
)
