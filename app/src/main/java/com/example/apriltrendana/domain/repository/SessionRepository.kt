package com.example.apriltrendana.domain.repository

import com.example.apriltrendana.domain.model.SessionState
import com.example.apriltrendana.domain.model.User
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    val session: Flow<SessionState>

    suspend fun continueAsGuest()

    suspend fun login(email: String, password: String): Result<Unit>

    suspend fun signUp(
        firstName: String,
        lastName: String,
        dateOfBirth: String,
        email: String,
        password: String): Result<User>

    suspend fun logout()
}
