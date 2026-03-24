package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import com.example.apriltrendana.domain.model.CommentItem
import com.example.apriltrendana.domain.model.SentimentLabel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class CommentTab {
    All,
    Positive,
    Neutral,
    Negative,
}

class CommentsViewModel : ViewModel() {

    private val _selectedTab = MutableStateFlow(CommentTab.All)
    val selectedTab: StateFlow<CommentTab> = _selectedTab.asStateFlow()

    fun selectTab(tab: CommentTab) {
        _selectedTab.value = tab
    }

    fun commentsForTab(tab: CommentTab, all: List<CommentItem>): List<CommentItem> =
        when (tab) {
            CommentTab.All -> all
            CommentTab.Positive -> all.filter { it.sentiment == SentimentLabel.POSITIVE }
            CommentTab.Neutral -> all.filter { it.sentiment == SentimentLabel.NEUTRAL }
            CommentTab.Negative -> all.filter { it.sentiment == SentimentLabel.NEGATIVE }
        }
}
