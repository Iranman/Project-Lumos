package com.iranman.lumos.shared.plex

data class PlexAppInfo(
    val product: String = "Project Lumos",
    val clientId: String, // generate once and persist
    val device: String = "AndroidTV",
    val platform: String = "Android",
    val version: String = "0.1"
)
