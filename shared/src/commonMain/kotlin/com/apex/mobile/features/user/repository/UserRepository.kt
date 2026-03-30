package com.apex.mobile.features.user.repository

import com.apex.mobile.core.network.ApiResponse
import com.apex.mobile.core.network.safeApiCall
import com.apex.mobile.features.user.api.UserApi
import com.apex.mobile.features.user.model.User
import com.apex.mobile.features.user.model.UserListResponse

class UserRepository(private val userApi: UserApi) {

    suspend fun getUsers(query: String? = null): ApiResponse<UserListResponse> {
        return safeApiCall {
            userApi.getUsers(query)
        }
    }

    suspend fun getUserDetails(userId: String): ApiResponse<OrgUser> {
        return safeApiCall {
            userApi.getUserDetails(userId).data.user
        }
    }
}
