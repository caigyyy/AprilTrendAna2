package com.example.apriltrendana.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SignUpUiState(
    val firstName: String = "",
    val lastName: String = "",
    val dateOfBirth: String = "",
    val email: String = "",
    val password: String = "",
    val firstNameError: String? = null,
    val lastNameError: String? = null,
    val dobError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val formError: String? = null,
    val isLoading: Boolean = false,
)

class AuthSignUpViewModel(
    private val sessionRepository: SessionRepository,
) : ViewModel() {

    private val _ui = MutableStateFlow(SignUpUiState())
    val ui: StateFlow<SignUpUiState> = _ui.asStateFlow()

    fun onFirstName(value: String) {
        _ui.update { it.copy(firstName = value, firstNameError = null, formError = null) }
    }

    fun onLastName(value: String) {
        _ui.update { it.copy(lastName = value, lastNameError = null, formError = null) }
    }

    fun onDob(value: String) {
        _ui.update { it.copy(dateOfBirth = value, dobError = null, formError = null) }
    }

    fun onEmail(value: String) {
        _ui.update { it.copy(email = value, emailError = null, formError = null) }
    }

    fun onPassword(value: String) {
        _ui.update { it.copy(password = value, passwordError = null, formError = null) }
    }

    fun submit(onSuccess: () -> Unit) {
        val s = _ui.value
        var ok = true
        if (s.firstName.isBlank()) {
            _ui.update { it.copy(firstNameError = "First name is required.") }
            ok = false
        }
        if (s.lastName.isBlank()) {
            _ui.update { it.copy(lastNameError = "Last name is required.") }
            ok = false
        }
        if (s.dateOfBirth.isBlank()) {
            _ui.update { it.copy(dobError = "Date of birth is required.") }
            ok = false
        }
        if (s.email.isBlank()) {
            _ui.update { it.copy(emailError = "Email is required.") }
            ok = false
        }
        if (s.password.isBlank()) {
            _ui.update { it.copy(passwordError = "Password is required.") }
            ok = false
        }
        if (!ok) return

        viewModelScope.launch {
            _ui.update { it.copy(isLoading = true, formError = null) }
            val result = sessionRepository.signUp(
                firstName = s.firstName.trim(),
                lastName = s.lastName.trim(),
                dateOfBirth = s.dateOfBirth.trim(),
                email = s.email.trim(),
                password = s.password,
            )
            result.fold(
                onSuccess = {
                    _ui.update { it.copy(isLoading = false) }
                    onSuccess()
                },
                onFailure = { e ->
                    _ui.update {
                        it.copy(isLoading = false, formError = e.message ?: "Unable to create account.")
                    }
                },
            )
        }
    }
}
