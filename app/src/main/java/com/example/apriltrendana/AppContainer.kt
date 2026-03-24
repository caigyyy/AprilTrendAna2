package com.example.apriltrendana

import android.content.Context
import com.example.apriltrendana.data.local.AppDatabase
import com.example.apriltrendana.data.local.SessionPreferencesStore
import com.example.apriltrendana.data.local.SettingsPreferencesStore
import com.example.apriltrendana.data.repository.AnalysisRepositoryImpl
import com.example.apriltrendana.data.repository.HistoryRepositoryImpl
import com.example.apriltrendana.data.repository.SessionRepositoryImpl
import com.example.apriltrendana.data.repository.SettingsRepositoryImpl
import com.example.apriltrendana.domain.repository.AnalysisRepository
import com.example.apriltrendana.domain.repository.HistoryRepository
import com.example.apriltrendana.domain.repository.SessionRepository
import com.example.apriltrendana.domain.repository.SettingsRepository
import com.example.apriltrendana.viewmodel.AppViewModelFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class AppContainer(context: Context) {
    private val applicationScope = CoroutineScope(SupervisorJob())

    private val database = AppDatabase.build(context.applicationContext)
    private val historyDao = database.historyDao()

    private val settingsStore = SettingsPreferencesStore(context.applicationContext)
    private val sessionStore = SessionPreferencesStore(context.applicationContext)

    val settingsRepository: SettingsRepository = SettingsRepositoryImpl(settingsStore)
    val sessionRepository: SessionRepository = SessionRepositoryImpl(sessionStore)

    val historyRepository: HistoryRepository = HistoryRepositoryImpl(
        dao = historyDao,
        appScope = applicationScope,
    )

    val analysisRepository: AnalysisRepository = AnalysisRepositoryImpl(historyRepository)

    val viewModelFactory: AppViewModelFactory = AppViewModelFactory(
        sessionRepository = sessionRepository,
        settingsRepository = settingsRepository,
        historyRepository = historyRepository,
        analysisRepository = analysisRepository,
    )
}
