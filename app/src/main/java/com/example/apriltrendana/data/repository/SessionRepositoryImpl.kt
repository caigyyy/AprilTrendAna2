package com.example.apriltrendana.data.repository

import android.util.Patterns
import com.example.apriltrendana.data.local.SessionPreferencesStore
import com.example.apriltrendana.domain.model.SessionState
import com.example.apriltrendana.domain.model.User
import com.example.apriltrendana.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class SessionRepositoryImpl(
    private val store: SessionPreferencesStore,
) : SessionRepository {
    override val session: Flow<SessionState> = store.sessionFlow

    override suspend fun continueAsGuest() {
        store.setGuest()
    }

    override suspend fun login(email: String, password: String): Result<Unit> {
        if (email.isBlank()) return Result.failure(IllegalArgumentException("Please enter your email address."))
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return Result.failure(IllegalArgumentException("That email doesn't look quite right."))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("Password must be at least 6 characters."))
        }
        val user = User(
            id = UUID.randomUUID().toString(),
            email = email.trim(),
            firstName = "Trend",
            lastName = "Analyst",
            dateOfBirth = "",
        )
        store.setUser(user)
        return Result.success(Unit)
    }

    override suspend fun signUp(
        firstName: String,
        lastName: String,
        dateOfBirth: String,
        email: String,
        password: String,
    ): Result<User> {
        if (firstName.isBlank() || lastName.isBlank()) {
            return Result.failure(IllegalArgumentException("Please enter your first and last name."))
        }
        if (dateOfBirth.isBlank()) {
            return Result.failure(IllegalArgumentException("Please add your date of birth."))
        }
        if (email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return Result.failure(IllegalArgumentException("Please enter a valid email address."))
        }
        if (password.length < 8) {
            return Result.failure(IllegalArgumentException("Choose a password with at least 8 characters."))
        }
        val user = User(
            id = UUID.randomUUID().toString(),
            email = email.trim(),
            firstName = firstName.trim(),
            lastName = lastName.trim(),
            dateOfBirth = dateOfBirth.trim(),
        )
        store.setUser(user)
        return Result.success(user)
    }

    override suspend fun logout() {
        store.clear()
    }
}
