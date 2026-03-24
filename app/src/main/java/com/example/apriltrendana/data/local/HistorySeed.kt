package com.example.apriltrendana.data.local

import com.example.apriltrendana.domain.model.HistoryItem
import java.util.UUID

internal fun mockSeedHistory(): List<HistoryItem> = listOf(
    HistoryItem(
        id = UUID.randomUUID().toString(),
        title = "Nike Just do it! Advertisement",
        sourceUrl = "https://www.instagram.com/p/mocknike",
        platformKey = "instagram",
        analyzedAt = System.currentTimeMillis() - 86_400_000L * 5,
        positiveCount = 42,
        neutralCount = 10,
        negativeCount = 8,
        insightSnippet = "The word 'Inspired' has been commented 34 times.",
    ),
    HistoryItem(
        id = UUID.randomUUID().toString(),
        title = "Cola-Cola Summer Campaign",
        sourceUrl = "https://www.facebook.com/mockcola",
        platformKey = "facebook",
        analyzedAt = System.currentTimeMillis() - 86_400_000L * 4,
        positiveCount = 30,
        neutralCount = 12,
        negativeCount = 15,
        insightSnippet = "The word 'Refreshing' has been commented 21 times.",
    ),
    HistoryItem(
        id = UUID.randomUUID().toString(),
        title = "Apple iPhone Advertisement",
        sourceUrl = "https://www.facebook.com/mockapple",
        platformKey = "facebook",
        analyzedAt = System.currentTimeMillis() - 86_400_000L * 3,
        positiveCount = 55,
        neutralCount = 8,
        negativeCount = 5,
        insightSnippet = "The word 'Camera' has been commented 40 times.",
    ),
    HistoryItem(
        id = UUID.randomUUID().toString(),
        title = "Amazon Prime Deal Post",
        sourceUrl = "https://twitter.com/mockamazon",
        platformKey = "twitter",
        analyzedAt = System.currentTimeMillis() - 86_400_000L * 2,
        positiveCount = 20,
        neutralCount = 20,
        negativeCount = 20,
        insightSnippet = "The word 'Deal' has been commented 28 times.",
    ),
    HistoryItem(
        id = UUID.randomUUID().toString(),
        title = "McDonald's Promotional Offer",
        sourceUrl = "https://www.facebook.com/mockmcd",
        platformKey = "facebook",
        analyzedAt = System.currentTimeMillis() - 86_400_000L,
        positiveCount = 18,
        neutralCount = 14,
        negativeCount = 10,
        insightSnippet = "The word 'Offer' has been commented 16 times.",
    ),
)

internal fun HistoryItem.toEntity() = HistoryEntity(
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
