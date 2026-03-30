package com.apex.mobile.features.organization

import cafe.adriel.voyager.core.model.StateScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.features.organization.model.CreateOrganizationRequest
import com.apex.mobile.features.organization.repository.OrganizationRepository
import kotlinx.coroutines.launch

data class OrganizationState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

class OrganizationViewModel(
    private val orgRepository: OrganizationRepository
) : StateScreenModel<OrganizationState>(OrganizationState()) {

    fun create(request: CreateOrganizationRequest) {
        screenModelScope.launch {
            mutableState.value = OrganizationState(isLoading = true)

            when (val response = orgRepository.createNewOrganization(request)) {
                is ApiResponse.Success -> {
                    mutableState.value = OrganizationState(isLoading = false, isSuccess = true)
                }
                is ApiResponse.Error -> {
                    mutableState.value = OrganizationState(
                        isLoading = false,
                        error = response.message
                    )
                }
                is ApiResponse.Loading -> {}
            }
        }
    }
}
