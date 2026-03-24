package com.example.apriltrendana.data.repository

import com.example.apriltrendana.data.local.SettingsPreferencesStore
import com.example.apriltrendana.domain.model.SettingsState
import com.example.apriltrendana.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val store: SettingsPreferencesStore,
) : SettingsRepository {
    override val settings: Flow<SettingsState> = store.settingsFlow

    override suspend fun setDarkTheme(enabled: Boolean) {
        store.setDarkTheme(enabled)
    }

    override suspend fun setNotificationsEnabled(enabled: Boolean) {
        store.setNotifications(enabled)
    }
}
