package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.model.SessionState
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ProfileViewModel(
    sessionRepository: SessionRepository,
) : ViewModel() {

    val session: StateFlow<SessionState> =
        sessionRepository.session
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                SessionState(),
            )
}
