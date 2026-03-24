package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.ui.components.AnalysisProgressChecklist
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme
import com.example.apriltrendana.viewmodel.AnalyseNavigationEvent
import com.example.apriltrendana.viewmodel.AnalyseViewModel

@Composable
fun AnalyseScreen(
    viewModel: AnalyseViewModel,
    onNavigate: (AnalyseNavigationEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { onNavigate(it) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Analyse", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = ui.url,
            onValueChange = viewModel::onUrlChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Social media post URL") },
            placeholder = { Text("Input the Social Media URL Post") },
            enabled = !ui.isAnalyzing,
            singleLine = true,
            isError = ui.urlError != null,
            supportingText = { ui.urlError?.let { Text(it) } },
        )
        Button(
            onClick = { viewModel.startAnalysis() },
            enabled = !ui.isAnalyzing,
            modifier = Modifier.fillMaxWidth(),
        ) {
            if (ui.isAnalyzing) {
                Text("Analysing…")
            } else {
                Text("Analyse")
            }
        }
        if (ui.isAnalyzing) {
            CircularProgressIndicator()
        }
        ui.errorMessage?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        AnalysisProgressChecklist(checklist = ui.checklist)
    }
}

@Preview(showBackground = true)
@Composable
private fun AnalysePreview() {
    AprilTrendAnaTheme {
        Text("Analyse preview")
    }
}
