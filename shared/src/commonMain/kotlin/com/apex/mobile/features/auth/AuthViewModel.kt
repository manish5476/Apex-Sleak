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
    val error: String? = null,
    val showSessionLimitDialog: Boolean = false
)

class AuthViewModel(
    private val authRepository: AuthRepository,
    private val tokenManager: TokenManager
) : StateScreenModel<AuthState>(AuthState()) {

    fun login(email: String, password: String, uniqueShopId: String, forceLogout: Boolean = false) {
        screenModelScope.launch {
            mutableState.value = state.value.copy(
                isLoading = true, 
                error = null, 
                showSessionLimitDialog = false
            )

            val request = LoginRequest(
                email = email,
                password = password,
                uniqueShopId = uniqueShopId,
                forceLogout = forceLogout,
            )
            
            when (val response = authRepository.login(request)) {
                is ApiResponse.Success -> {
                    mutableState.value = state.value.copy(isLoading = false, isSuccess = true)
                }
                is ApiResponse.Error -> {
                    if (response.code == 409) {
                        mutableState.value = state.value.copy(
                            isLoading = false,
                            showSessionLimitDialog = true
                        )
                    } else {
                        mutableState.value = state.value.copy(
                            isLoading = false,
                            error = response.message
                        )
                    }
                }
                is ApiResponse.Loading -> {}
            }
        }
    }

    fun dismissSessionLimitDialog() {
        mutableState.value = state.value.copy(showSessionLimitDialog = false)
    }
}
