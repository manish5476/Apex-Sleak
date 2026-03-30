package com.apex.mobile.features.organization.api

import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.features.organization.model.*
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class OrganizationApi(private val client: HttpClient) {
    suspend fun createNewOrganization(data: CreateOrganizationRequest): OrganizationResponse {
        return client.post(ApexApiPaths.Organization.CREATE) {
            contentType(ContentType.Application.Json)
            setBody(data)
        }.body()
    }

    suspend fun getMyOrganization(): OrganizationResponse {
        return client.get(ApexApiPaths.Organization.MY_ORGANIZATION).body()
    }

    suspend fun updateMyOrganization(data: UpdateOrganizationRequest): OrganizationResponse {
        return client.patch(ApexApiPaths.Organization.MY_ORGANIZATION) {
            contentType(ContentType.Application.Json)
            setBody(data)
        }.body()
    }
}
