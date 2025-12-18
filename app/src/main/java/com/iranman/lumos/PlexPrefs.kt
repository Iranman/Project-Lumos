package com.iranman.lumos

import android.content.Context
import java.util.UUID

class PlexPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("plex_prefs", Context.MODE_PRIVATE)

    fun getOrCreateClientId(): String {
        val existing = prefs.getString("client_id", null)
        if (!existing.isNullOrBlank()) return existing

        val newId = UUID.randomUUID().toString()
        prefs.edit().putString("client_id", newId).apply()
        return newId
    }

    fun saveToken(token: String) {
        prefs.edit().putString("plex_token", token).apply()
    }

    fun loadToken(): String? = prefs.getString("plex_token", null)

    fun clearToken() {
        prefs.edit().remove("plex_token").apply()
    }
}
