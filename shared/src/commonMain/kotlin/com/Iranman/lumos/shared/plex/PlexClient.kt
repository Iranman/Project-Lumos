package com.iranman.lumos.shared.plex

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class PlexClient(
    private val baseUrl: String, // ex: "http://192.168.0.250:32400"
    private val token: String
) {
    private val client = HttpClient(httpClientEngine()) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    /**
     * Simple "hello world" call:
     * /identity returns the server identity info as XML.
     * We’ll just return it as raw text for now.
     */
    suspend fun getServerIdentityRaw(): String {
        return client.get("$baseUrl/identity") {
            header("X-Plex-Token", token)
            header("Accept", "application/xml")
        }.bodyAsText()
    }
}
