package com.example.apriltrendana.domain.model

data class SessionState(
    val user: User? = null,
    val isGuest: Boolean = false,
) {
    val isAuthenticated: Boolean get() = user != null
    val canUseApp: Boolean get() = user != null || isGuest
}
