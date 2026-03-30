package com.apex.mobile.features.user.api

import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.features.user.model.UserDetailResponse
import com.apex.mobile.features.user.model.UserListResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class UserApi(private val client: HttpClient) {

    suspend fun getUsers(
        query: String? = null,
        limit: Int = 50,
        page: Int = 1
    ): UserListResponse {
        return client.get(ApexApiPaths.Users.BASE) {
            if (!query.isNullOrBlank()) parameter("q", query)
            parameter("limit", limit)
            parameter("page", page)
        }.body()
    }

    suspend fun getUserDetails(userId: String): UserDetailResponse {
        return client.get(ApexApiPaths.Users.user(userId)).body()
    }
}
