package com.apex.mobile.features.auth

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.features.auth.model.SignupRequest
import com.apex.mobile.features.auth.repository.AuthRepository
import kotlinx.coroutines.launch

data class SignupState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

class SignupViewModel(
    private val authRepository: AuthRepository
) : StateScreenModel<SignupState>(SignupState()) {

    fun signup(request: SignupRequest) {
        screenModelScope.launch {
            mutableState.value = SignupState(isLoading = true)

            when (val response = authRepository.signup(request)) {
                is ApiResponse.Success -> {
                    mutableState.value = SignupState(isLoading = false, isSuccess = true)
                }
                is ApiResponse.Error -> {
                    mutableState.value = SignupState(
                        isLoading = false,
                        error = response.message
                    )
                }
                is ApiResponse.Loading -> {}
            }
        }
    }
}
