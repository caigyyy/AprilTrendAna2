package com.example.apriltrendana.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.apriltrendana.domain.model.SessionState
import com.example.apriltrendana.domain.model.SettingsState
import com.example.apriltrendana.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "trendana_settings")
private val Context.sessionDataStore: DataStore<Preferences> by preferencesDataStore(name = "trendana_session")

class SettingsPreferencesStore(context: Context) {
    private val ds = context.settingsDataStore

    private object Keys {
        val DARK = booleanPreferencesKey("dark_theme")
        val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")
        val LANGUAGE = stringPreferencesKey("language")
    }

    val settingsFlow: Flow<SettingsState> = ds.data.map { p ->
        SettingsState(
            darkTheme = p[Keys.DARK] ?: false,
            notificationsEnabled = p[Keys.NOTIFICATIONS] ?: false,
            language = p[Keys.LANGUAGE] ?: "English (UK)",
        )
    }

    suspend fun setDarkTheme(value: Boolean) {
        ds.edit { it[Keys.DARK] = value }
    }

    suspend fun setNotifications(value: Boolean) {
        ds.edit { it[Keys.NOTIFICATIONS] = value }
    }
}

class SessionPreferencesStore(context: Context) {
    private val ds = context.sessionDataStore

    private object Keys {
        val IS_GUEST = booleanPreferencesKey("is_guest")
        val USER_ID = stringPreferencesKey("user_id")
        val EMAIL = stringPreferencesKey("user_email")
        val FIRST = stringPreferencesKey("user_first")
        val LAST = stringPreferencesKey("user_last")
        val DOB = stringPreferencesKey("user_dob")
    }

    val sessionFlow: Flow<SessionState> = ds.data.map { p ->
        val guest = p[Keys.IS_GUEST] ?: false
        val id = p[Keys.USER_ID].orEmpty()
        if (guest) {
            SessionState(isGuest = true, user = null)
        } else if (id.isNotBlank()) {
            val user = User(
                id = id,
                email = p[Keys.EMAIL].orEmpty(),
                firstName = p[Keys.FIRST].orEmpty(),
                lastName = p[Keys.LAST].orEmpty(),
                dateOfBirth = p[Keys.DOB].orEmpty(),
            )
            SessionState(isGuest = false, user = user)
        } else {
            SessionState()
        }
    }

    suspend fun setGuest() {
        ds.edit {
            it[Keys.IS_GUEST] = true
            it[Keys.USER_ID] = ""
            it[Keys.EMAIL] = ""
            it[Keys.FIRST] = ""
            it[Keys.LAST] = ""
            it[Keys.DOB] = ""
        }
    }

    suspend fun setUser(user: User) {
        ds.edit {
            it[Keys.IS_GUEST] = false
            it[Keys.USER_ID] = user.id
            it[Keys.EMAIL] = user.email
            it[Keys.FIRST] = user.firstName
            it[Keys.LAST] = user.lastName
            it[Keys.DOB] = user.dateOfBirth
        }
    }

    suspend fun clear() {
        ds.edit {
            it[Keys.IS_GUEST] = false
            it[Keys.USER_ID] = ""
            it[Keys.EMAIL] = ""
            it[Keys.FIRST] = ""
            it[Keys.LAST] = ""
            it[Keys.DOB] = ""
        }
    }
}
