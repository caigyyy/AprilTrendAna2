package com.example.apriltrendana.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apriltrendana.domain.model.WordCount

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordCloudPlaceholder(
    words: List<WordCount>,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val palette = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.tertiary,
            MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
        )
        words.take(10).forEachIndexed { index, wc ->
            val sizeSp = (14 + (wc.count.coerceAtMost(6) * 2)).sp
            Text(
                text = wc.word,
                color = palette[index % palette.size],
                fontSize = sizeSp,
                fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Medium,
                modifier = Modifier.padding(4.dp),
            )
        }
    }
}
