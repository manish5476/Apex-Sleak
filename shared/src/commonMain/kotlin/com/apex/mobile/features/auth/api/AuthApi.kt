package com.apex.mobile.features.auth.api

import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.features.auth.model.*
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class AuthApi(private val client: HttpClient) {
    suspend fun login(request: LoginRequest): LoginResponse {
        return client.post(ApexApiPaths.Auth.LOGIN) {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun signup(request: SignupRequest): SignupResponse {
        return client.post(ApexApiPaths.Auth.SIGNUP) {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun logout() {
        client.post(ApexApiPaths.Auth.LOGOUT) {
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun logoutAll() {
        client.post(ApexApiPaths.Auth.LOGOUT_ALL) {
            contentType(ContentType.Application.Json)
        }
    }

    suspend fun verifyToken(): VerifyTokenResponse =
        client.get(ApexApiPaths.Auth.VERIFY_TOKEN) {
            contentType(ContentType.Application.Json)
        }.body()

    suspend fun forgotPassword(request: ForgotPasswordRequest): SimpleStatusResponse =
        client.post(ApexApiPaths.Auth.FORGOT_PASSWORD) {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
}
