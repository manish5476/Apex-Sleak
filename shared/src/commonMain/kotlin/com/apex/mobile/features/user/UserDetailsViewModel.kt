package com.apex.mobile.features.user

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.features.user.model.User
import com.apex.mobile.features.user.repository.UserRepository
import kotlinx.coroutines.launch

data class UserDetailsState(
    val isLoading: Boolean = false,
    val user: OrgUser? = null,
    val error: String? = null
)

class UserDetailsViewModel(
    private val userRepository: UserRepository
) : StateScreenModel<UserDetailsState>(UserDetailsState()) {

    fun loadUserDetails(userId: String) {
        screenModelScope.launch {
            mutableState.value = UserDetailsState(isLoading = true)
            
            when (val response = userRepository.getUserDetails(userId)) {
                is ApiResponse.Success -> {
                    mutableState.value = UserDetailsState(
                        isLoading = false,
                        user = response.data
                    )
                }
                is ApiResponse.Error -> {
                    mutableState.value = UserDetailsState(
                        isLoading = false,
                        error = response.message
                    )
                }
                is ApiResponse.Loading -> {}
            }
        }
    }
}
