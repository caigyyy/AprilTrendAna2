package com.example.apriltrendana.domain.model

data class SettingsState(
    val darkTheme: Boolean,
    val notificationsEnabled: Boolean,
    val language: String = "English (UK)",
)
