package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.domain.model.CommentItem
import com.example.apriltrendana.viewmodel.CommentTab
import com.example.apriltrendana.viewmodel.CommentsViewModel
import com.example.apriltrendana.viewmodel.ResultsViewModel

@Composable
fun CommentsScreen(
    resultsViewModel: ResultsViewModel,
    commentsViewModel: CommentsViewModel,
    modifier: Modifier = Modifier,
) {
    val result by resultsViewModel.result.collectAsStateWithLifecycle()
    val tab by commentsViewModel.selectedTab.collectAsStateWithLifecycle()

    val title = result?.let { "Sentiment Analysis for ${it.campaignTitle}" }
        ?: "Sentiment Analysis"
    val comments = result?.comments.orEmpty()
    val filtered = commentsViewModel.commentsForTab(tab, comments)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(vertical = 8.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text("Comments", style = MaterialTheme.typography.titleLarge)
        }
        val tabs = CommentTab.entries
        ScrollableTabRow(selectedTabIndex = tabs.indexOf(tab).coerceAtLeast(0)) {
            tabs.forEach { t ->
                Tab(
                    selected = tab == t,
                    onClick = { commentsViewModel.selectTab(t) },
                    text = { Text(t.name) },
                )
            }
        }
        if (filtered.isEmpty()) {
            Text(
                "No comments in this category yet.",
                modifier = Modifier.padding(24.dp),
                style = MaterialTheme.typography.bodyLarge,
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(16.dp),
            ) {
                items(filtered, key = { it.id }) { item ->
                    CommentCard(item)
                }
            }
        }
    }
}

@Composable
private fun CommentCard(item: CommentItem) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Text(
            text = item.text,
            modifier = Modifier.padding(14.dp),
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
