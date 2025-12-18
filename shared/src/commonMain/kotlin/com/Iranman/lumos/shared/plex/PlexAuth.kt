package com.iranman.lumos.shared.plex

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.delay
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlin.time.TimeSource

class PlexAuth(
    private val product: String,
    private val clientId: String
) {
    private val client = HttpClient(httpClientEngine()) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    @Serializable
    internal data class PinCreateBody(val strong: Boolean = true)

    @Serializable
    data class PinCreateResponse(
        val id: Long,
        val code: String
    )

    @Serializable
    data class PinStatusResponse(
        val authToken: String?
    )

    suspend fun requestPin(): PinCreateResponse {
        return client.post("https://plex.tv/api/v2/pins") {
            header("Accept", "application/json")
            header("X-Plex-Product", product)
            header("X-Plex-Client-Identifier", clientId)
            contentType(ContentType.Application.Json)
            setBody(PinCreateBody(strong = true))
        }.body()
    }

    suspend fun pollForToken(
        pinId: Long,
        timeoutMs: Long = 120_000,
        pollIntervalMs: Long = 2_500
    ): String {
        val start = TimeSource.Monotonic.markNow()
        while (start.elapsedNow().inWholeMilliseconds < timeoutMs) {
            val status: PinStatusResponse =
                client.get("https://plex.tv/api/v2/pins/$pinId") {
                    header("Accept", "application/json")
                    header("X-Plex-Product", product)
                    header("X-Plex-Client-Identifier", clientId)
                }.body()

            val token = status.authToken
            if (!token.isNullOrBlank()) return token

            delay(pollIntervalMs)
        }
        throw Exception("Timed out waiting for Plex approval")
    }

    fun buildApproveUrl(code: String): String {
        return "https://app.plex.tv/auth#?clientID=$clientId&code=$code"
    }
}
