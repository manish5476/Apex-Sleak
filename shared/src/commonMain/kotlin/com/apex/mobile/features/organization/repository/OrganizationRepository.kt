package com.apex.mobile.features.organization.repository

import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.core.network.safeApiCall
import com.apex.mobile.features.organization.api.OrganizationApi
import com.apex.mobile.features.organization.model.*

class OrganizationRepository(
    private val orgApi: OrganizationApi
) {
    suspend fun createNewOrganization(data: CreateOrganizationRequest): ApiResponse<OrganizationResponse> {
        return safeApiCall {
            orgApi.createNewOrganization(data)
        }
    }

    suspend fun getMyOrganization(): ApiResponse<OrganizationResponse> {
        return safeApiCall {
            orgApi.getMyOrganization()
        }
    }

    suspend fun updateMyOrganization(data: UpdateOrganizationRequest): ApiResponse<OrganizationResponse> {
        return safeApiCall {
            orgApi.updateMyOrganization(data)
        }
    }
}
