package com.apex.mobile.features.auth

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.core.storage.TokenManager
import com.apex.mobile.features.auth.model.LoginRequest
import com.apex.mobile.features.auth.repository.AuthRepository
import kotlinx.coroutines.launch

data class AuthState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : StateScreenModel<AuthState>(AuthState()) {

    fun login(email: String, password: String,uniqueShopId: String) {
        screenModelScope.launch {
            mutableState.value = AuthState(isLoading = true)

            // Matches Angular logic exactly:
            val request = LoginRequest(
                email = email,
                password = password,
                uniqueShopId = uniqueShopId
                ,
                // Angular always includes `forceLogout` (default false).
                forceLogout = false,
            )
            
            when (val response = authRepository.login(request)) {
                is ApiResponse.Success -> {
                    // tokenManager.accessToken was already set inside the AuthRepository
                    mutableState.value = AuthState(isLoading = false, isSuccess = true)
                }
                is ApiResponse.Error -> {
                    mutableState.value = AuthState(
                        isLoading = false,
                        error = response.message
                    )
                }
                is ApiResponse.Loading -> {}
            }
        }
    }
}
