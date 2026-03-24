package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.launch

class WelcomeViewModel(
    private val sessionRepository: SessionRepository,
) : ViewModel() {

    fun continueAsGuest(onDone: () -> Unit) {
        viewModelScope.launch {
            sessionRepository.continueAsGuest()
            onDone()
        }
    }
}
