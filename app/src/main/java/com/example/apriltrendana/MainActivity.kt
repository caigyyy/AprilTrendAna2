package com.example.apriltrendana

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apriltrendana.domain.model.SettingsState
import com.example.apriltrendana.navigation.TrendAnaNavHost
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as TrendAnaApplication).container
        setContent {
            val settings by container.settingsRepository.settings.collectAsStateWithLifecycle(
                initialValue = SettingsState(darkTheme = false, notificationsEnabled = false),
            )
            AprilTrendAnaTheme(darkTheme = settings.darkTheme, dynamicColor = false) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TrendAnaNavHost()
                }
            }
        }
    }
}
