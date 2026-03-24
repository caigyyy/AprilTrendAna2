package com.example.apriltrendana.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val ColorWhite = Color(0xFFFFFFFF)

private val LightScheme = lightColorScheme(
    primary = TrendAnaBlue,
    onPrimary = ColorWhite,
    primaryContainer = TrendAnaSurfaceTint,
    onPrimaryContainer = TrendAnaBlueDark,
    secondary = TrendAnaBlueDark,
    onSecondary = ColorWhite,
    tertiary = SentimentNeutral,
    background = ColorWhite,
    onBackground = Color(0xFF1B1D21),
    surface = ColorWhite,
    onSurface = Color(0xFF1B1D21),
    surfaceVariant = TrendAnaNeutralSurface,
    onSurfaceVariant = Color(0xFF5C5F66),
    error = ErrorRed,
    onError = ColorWhite,
)

private val DarkScheme = darkColorScheme(
    primary = TrendAnaBlue,
    onPrimary = ColorWhite,
    primaryContainer = TrendAnaBlueDark,
    onPrimaryContainer = TrendAnaSurfaceTint,
    secondary = TrendAnaSurfaceTint,
    onSecondary = TrendAnaBlueDark,
    tertiary = SentimentNeutral,
    background = Color(0xFF121316),
    onBackground = Color(0xFFE6E8EF),
    surface = Color(0xFF1B1D21),
    onSurface = Color(0xFFE6E8EF),
    surfaceVariant = Color(0xFF2C2F36),
    onSurfaceVariant = Color(0xFFC5C8D1),
    error = ErrorRed,
    onError = ColorWhite,
)

@Composable
fun AprilTrendAnaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkScheme
        else -> LightScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
