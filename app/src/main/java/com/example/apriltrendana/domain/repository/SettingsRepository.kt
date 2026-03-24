package com.example.apriltrendana.domain.repository

import com.example.apriltrendana.domain.model.SettingsState
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<SettingsState>

    suspend fun setDarkTheme(enabled: Boolean)

    suspend fun setNotificationsEnabled(enabled: Boolean)
}
