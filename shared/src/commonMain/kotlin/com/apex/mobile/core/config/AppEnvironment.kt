package com.apex.mobile.core.config

/**
 * Mirrors Angular `src/environments/environment*.ts`: [apiUrl], [socketUrl], [production].
 * Values are supplied by [com.apex.mobile.core.di.platformModule] per platform (Gradle flavors on Android).
 */
data class AppEnvironment(
    val apiUrl: String,
    val socketUrl: String,
    val production: Boolean,
)
