package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.domain.model.AnalysisResult
import com.example.apriltrendana.ui.components.SentimentDonutChart
import com.example.apriltrendana.ui.components.WordCloudPlaceholder
import com.example.apriltrendana.viewmodel.ResultsViewModel

@Composable
fun ResultsScreen(
    viewModel: ResultsViewModel,
    onOpenComments: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val result by viewModel.result.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Results", style = MaterialTheme.typography.headlineMedium)
        if (result == null) {
            Text("Run an analysis to see sentiment insights here.")
        } else {
            val r = result!!
            SentimentSection(r)
            InsightSection(r)
            OutlinedButton(onClick = onOpenComments, modifier = Modifier.fillMaxWidth()) {
                Text("View comments by category")
            }
        }
    }
}

@Composable
private fun SentimentSection(result: AnalysisResult) {
    val total = result.totalComments.coerceAtLeast(1)
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        SentimentDonutChart(
            positive = result.positiveCount.toFloat(),
            neutral = result.neutralCount.toFloat(),
            negative = result.negativeCount.toFloat(),
        )
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Text("Positive", style = MaterialTheme.typography.labelLarge)
            Text(
                "${result.positiveCount} (${percent(result.positiveCount, total)}%)",
                fontWeight = FontWeight.SemiBold,
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text("Negative", style = MaterialTheme.typography.labelLarge)
            Text(
                "${result.negativeCount} (${percent(result.negativeCount, total)}%)",
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
    val negShare = result.negativeCount.toFloat() / total.toFloat()
    LinearProgressIndicator(
        progress = { negShare },
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp),
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text("Neutral: ${result.neutralCount} (${percent(result.neutralCount, total)}%)")
    }
}

@Composable
private fun InsightSection(result: AnalysisResult) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                "Most Common Words Insights",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
            WordCloudPlaceholder(words = result.topWords)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                result.highlightedInsight,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium,
            )
        }
    }
}

private fun percent(part: Int, total: Int): Int =
    ((part * 100f) / total).toInt()
