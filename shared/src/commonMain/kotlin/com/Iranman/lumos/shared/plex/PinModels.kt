package com.iranman.lumos.shared.plex

import kotlinx.serialization.Serializable

@Serializable
data class PinCreateResponse(
    val id: Long,
    val code: String
)

@Serializable
data class PinStatusResponse(
    val id: Long,
    val code: String? = null,
    val authToken: String? = null,
    val expiresAt: String? = null
)