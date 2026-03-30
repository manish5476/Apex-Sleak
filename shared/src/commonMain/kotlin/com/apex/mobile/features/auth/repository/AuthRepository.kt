package com.apex.mobile.features.auth.repository

import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.core.network.safeApiCall
import com.apex.mobile.core.session.SessionStore
import com.apex.mobile.core.socket.ApexSocketGateway
import com.apex.mobile.core.storage.TokenManager
import com.apex.mobile.features.auth.api.AuthApi
import com.apex.mobile.features.auth.model.*

class AuthRepository(
    private val authApi: AuthApi,
    private val tokenManager: TokenManager,
    private val sessionStore: SessionStore,
    private val socketGateway: ApexSocketGateway,
) {
    suspend fun login(request: LoginRequest): ApiResponse<LoginResponse> {
        return safeApiCall {
            val response = authApi.login(request)
            tokenManager.accessToken = response.token
            if (response.refreshToken != null) {
                tokenManager.refreshToken = response.refreshToken
            }
            val user = response.data.user
            sessionStore.userId = user._id
            sessionStore.organizationId = user.organizationId
            response.data.organization?.let { org ->
                sessionStore.organizationName = org.name
                sessionStore.uniqueShopId = org.uniqueShopId
            }
            socketGateway.connect()
            response
        }
    }

    suspend fun signup(request: SignupRequest): ApiResponse<SignupResponse> {
        return safeApiCall {
            authApi.signup(request)
        }
    }

    suspend fun logout() {
        socketGateway.disconnect()
        safeApiCall { authApi.logout() }
        tokenManager.clear()
        sessionStore.clear()
    }
}
