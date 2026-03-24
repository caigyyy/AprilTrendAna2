package com.example.apriltrendana.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.ui.components.TrendAnaLogoRow
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme
import com.example.apriltrendana.viewmodel.SplashDestination
import com.example.apriltrendana.viewmodel.SplashViewModel

@Composable
fun SplashScreen(
    viewModel: SplashViewModel,
    onNavigate: (SplashDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val destination by viewModel.destination.collectAsStateWithLifecycle()
    LaunchedEffect(destination) {
        val d = destination ?: return@LaunchedEffect
        onNavigate(d)
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        TrendAnaLogoRow()
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashPreview() {
    AprilTrendAnaTheme {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            TrendAnaLogoRow()
        }
    }
}
