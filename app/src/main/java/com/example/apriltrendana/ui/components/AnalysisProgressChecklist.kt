package com.example.apriltrendana.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.apriltrendana.viewmodel.AnalyseChecklist

@Composable
fun AnalysisProgressChecklist(
    checklist: AnalyseChecklist,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ChecklistRow(
            label = "Receiving Comments",
            complete = checklist.receivingComplete,
        )
        ChecklistRow(
            label = "Cleaning Text",
            complete = checklist.cleaningComplete,
        )
        ChecklistRow(
            label = "Classifying Sentiment",
            complete = checklist.classifyingComplete,
        )
    }
}

@Composable
private fun ChecklistRow(
    label: String,
    complete: Boolean,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val bg =
            if (complete) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
        val fg =
            if (complete) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.surface
        BoxTint(
            background = bg,
            content = {
                if (complete) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = fg)
                }
            },
        )
        Spacer(modifier = Modifier.padding(8.dp))
        Text(label, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
private fun BoxTint(
    background: androidx.compose.ui.graphics.Color,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(28.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(background)
            .padding(4.dp),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}
