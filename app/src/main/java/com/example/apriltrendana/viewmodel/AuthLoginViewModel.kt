package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val formError: String? = null,
    val isLoading: Boolean = false,
)

class AuthLoginViewModel(
    private val sessionRepository: SessionRepository,
) : ViewModel() {

    private val _ui = MutableStateFlow(LoginUiState())
    val ui: StateFlow<LoginUiState> = _ui.asStateFlow()

    fun onEmailChange(value: String) {
        _ui.update {
            it.copy(email = value, emailError = null, formError = null)
        }
    }

    fun onPasswordChange(value: String) {
        _ui.update {
            it.copy(password = value, passwordError = null, formError = null)
        }
    }

    fun submit(onSuccess: () -> Unit) {
        val email = _ui.value.email.trim()
        val password = _ui.value.password
        var valid = true
        if (email.isBlank()) {
            _ui.update { it.copy(emailError = "Email is required.") }
            valid = false
        }
        if (password.isBlank()) {
            _ui.update { it.copy(passwordError = "Password is required.") }
            valid = false
        }
        if (!valid) return

        viewModelScope.launch {
            _ui.update { it.copy(isLoading = true, formError = null) }
            val result = sessionRepository.login(email, password)
            result.fold(
                onSuccess = {
                    _ui.update { it.copy(isLoading = false) }
                    onSuccess()
                },
                onFailure = { e ->
                    _ui.update {
                        it.copy(isLoading = false, formError = e.message ?: "Unable to sign in.")
                    }
                },
            )
        }
    }
}
