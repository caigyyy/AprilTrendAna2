package com.example.apriltrendana.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme
import com.example.apriltrendana.ui.theme.SentimentNegative
import com.example.apriltrendana.ui.theme.SentimentNeutral
import com.example.apriltrendana.ui.theme.SentimentPositive
import kotlin.math.max

@Composable
fun SentimentDonutChart(
    positive: Float,
    neutral: Float,
    negative: Float,
    modifier: Modifier = Modifier,
) {
    val colors = listOf(SentimentPositive, SentimentNeutral, SentimentNegative)
    val total = max(positive + neutral + negative, 1f)
    val shares = listOf(positive, neutral, negative).map { it / total }

    Canvas(
        modifier = modifier
            .fillMaxWidth(0.85f)
            .aspectRatio(1f)
            .padding(8.dp),
    ) {
        val stroke = Stroke(width = size.minDimension * 0.14f, cap = StrokeCap.Round)
        var start = -90f
        shares.forEachIndexed { index, fraction ->
            val sweep = (fraction * 360f).coerceAtLeast(0.05f)
            drawArc(
                color = colors[index % colors.size],
                startAngle = start,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = Offset.Zero,
                size = Size(size.width, size.height),
                style = stroke,
            )
            start += sweep
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DonutPreview() {
    AprilTrendAnaTheme {
        SentimentDonutChart(positive = 5f, neutral = 4f, negative = 3f)
    }
}
