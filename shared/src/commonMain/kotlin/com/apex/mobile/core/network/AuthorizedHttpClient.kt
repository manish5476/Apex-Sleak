package com.apex.mobile.core.network

import com.apex.mobile.core.config.AppEnvironment
import com.apex.mobile.core.storage.TokenManager
import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.call.body
import io.ktor.client.plugins.ResponseException
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class RefreshTokenResponse(val token: String, val refreshToken: String? = null)

fun createAuthorizedHttpClient(tokenManager: TokenManager, environment: AppEnvironment): HttpClient {
    val apiRoot = environment.apiUrl.trimEnd('/')

    fun HttpClientConfig<*>.configureBase(apiUrl: String) {
        expectSuccess = true
        install(ContentNegotiation) {
            json(
                Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
            )
        }
        defaultRequest {
            url(apiUrl)
            contentType(ContentType.Application.Json)
        }
    }

    val refreshClient = HttpClient {
        configureBase(apiRoot)
    }

    return HttpClient {
        configureBase(apiRoot)

        install(Auth) {
            bearer {
                loadTokens {
                    val token = tokenManager.accessToken
                    if (token != null) {
                        BearerTokens(token, tokenManager.refreshToken ?: "")
                    } else null
                }

                refreshTokens {
                    try {
                        val currentRefreshToken = tokenManager.refreshToken
                        if (currentRefreshToken.isNullOrBlank()) return@refreshTokens null

                        val response = refreshClient.post(ApexApiPaths.Auth.REFRESH_TOKEN) {
                            header("Authorization", "Bearer $currentRefreshToken")
                            // Angular sends `{}` body for refresh-token; some backends validate body presence.
                            setBody(emptyMap<String, Any>())
                        }.body<RefreshTokenResponse>()

                        tokenManager.accessToken = response.token
                        if (response.refreshToken != null) {
                            tokenManager.refreshToken = response.refreshToken
                        }
                        BearerTokens(response.token, response.refreshToken ?: currentRefreshToken)
                    } catch (_: Exception) {
                        tokenManager.clear()
                        null
                    }
                }

                sendWithoutRequest { builder ->
                    val path = builder.url.build().encodedPath
                    path.contains("/auth/login") ||
                        path.contains("/auth/signup") ||
                        path.contains("/auth/forgotPassword") ||
                        path.contains("/auth/refresh-token") ||
                        path.contains("/auth/verify-token") ||
                        path.contains("/auth/resetPassword") ||
                        path.contains("/auth/verify-email")
                }
            }
        }
    }
}

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResponse<T> {
    return try {
        ApiResponse.Success(apiCall())
    } catch (e: Exception) {
        val (code, msg) = when (e) {
            is ResponseException -> {
                val status = e.response.status
                status.value to "API Error [${status.value}]: ${e.message ?: status.description}"
            }
            is kotlinx.serialization.SerializationException -> {
                null to "Data parse error: Please check if the server is returning the correct structure."
            }
            else -> null to (e.message ?: "Unknown API Error")
        }
        ApiResponse.Error(code = code, message = msg)
    }
}
