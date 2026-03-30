package com.apex.mobile.features.user

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.features.user.model.User
import com.apex.mobile.features.user.repository.UserRepository
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class UserListState(
    val isLoading: Boolean = false,
    val users: List<OrgUser> = emptyList(),
    val error: String? = null,
    val searchQuery: String = ""
)

@OptIn(FlowPreview::class)
class UserListViewModel(
    private val userRepository: UserRepository
) : StateScreenModel<UserListState>(UserListState()) {

    private val _searchQuery = MutableStateFlow("")
    
    init {
        // Debounced search
        _searchQuery
            .debounce(500L)
            .onEach { query ->
                loadUsers(query)
            }
            .launchIn(screenModelScope)
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        mutableState.value = state.value.copy(searchQuery = query)
    }

    fun loadUsers(query: String? = null) {
        screenModelScope.launch {
            mutableState.value = state.value.copy(isLoading = true, error = null)
            
            when (val response = userRepository.getUsers(query)) {
                is ApiResponse.Success -> {
                    mutableState.value = state.value.copy(
                        isLoading = false,
                        users = response.data.data
                    )
                }
                is ApiResponse.Error -> {
                    mutableState.value = state.value.copy(
                        isLoading = false,
                        error = response.message
                    )
                }
                is ApiResponse.Loading -> {}
            }
        }
    }
}
