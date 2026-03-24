package com.example.apriltrendana.data.mock

import com.example.apriltrendana.domain.model.WordCount

internal object WordFrequencyAnalyzer {
    private val wordRegex = Regex("[a-zA-Z']+")

    fun topWords(texts: Iterable<String>, limit: Int = 10): List<WordCount> {
        val counts = mutableMapOf<String, Int>()
        for (raw in texts) {
            for (match in wordRegex.findAll(raw.lowercase())) {
                val token = match.value.trim('\'')
                if (token.length < 2) continue
                if (token in StopWords.english) continue
                counts[token] = (counts[token] ?: 0) + 1
            }
        }
        return counts.entries
            .sortedByDescending { it.value }
            .take(limit)
            .map { WordCount(word = it.key.replaceFirstChar { c -> c.uppercase() }, count = it.value) }
    }

    fun insightSentence(top: WordCount?): String {
        if (top == null || top.count <= 0) {
            return "Add more comments to unlock deeper vocabulary insights."
        }
        return "The word '${top.word}' has been commented ${top.count} times."
    }
}
