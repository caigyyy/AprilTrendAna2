package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.apriltrendana.domain.repository.AnalysisRepository
import com.example.apriltrendana.domain.repository.HistoryRepository
import com.example.apriltrendana.domain.repository.SessionRepository
import com.example.apriltrendana.domain.repository.SettingsRepository

class AppViewModelFactory(
    private val sessionRepository: SessionRepository,
    private val settingsRepository: SettingsRepository,
    private val historyRepository: HistoryRepository,
    private val analysisRepository: AnalysisRepository,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(SplashViewModel::class.java) ->
                SplashViewModel(sessionRepository) as T

            modelClass.isAssignableFrom(WelcomeViewModel::class.java) ->
                WelcomeViewModel(sessionRepository) as T

            modelClass.isAssignableFrom(AuthLoginViewModel::class.java) ->
                AuthLoginViewModel(sessionRepository) as T

            modelClass.isAssignableFrom(AuthSignUpViewModel::class.java) ->
                AuthSignUpViewModel(sessionRepository) as T

            modelClass.isAssignableFrom(AnalyseViewModel::class.java) ->
                AnalyseViewModel(analysisRepository) as T

            modelClass.isAssignableFrom(ResultsViewModel::class.java) ->
                ResultsViewModel(analysisRepository) as T

            modelClass.isAssignableFrom(CommentsViewModel::class.java) ->
                CommentsViewModel() as T

            modelClass.isAssignableFrom(HistoryViewModel::class.java) ->
                HistoryViewModel(historyRepository) as T

            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(settingsRepository, sessionRepository) as T

            modelClass.isAssignableFrom(ProfileViewModel::class.java) ->
                ProfileViewModel(sessionRepository) as T

            else -> throw IllegalArgumentException("Unknown ViewModel ${modelClass.name}")
        }
    }
}
