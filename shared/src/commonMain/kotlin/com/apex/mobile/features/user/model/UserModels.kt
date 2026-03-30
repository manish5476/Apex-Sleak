package com.apex.mobile.features.user.model

import kotlinx.serialization.Serializable

@Serializable
data class OrgUser(
    val _id: String,
    val name: String,
    val email: String,
    val phone: String,
    val avatar: String? = null,
    val isOwner: Boolean = false,
    val isSuperAdmin: Boolean = false,
    val status: String,
    val isActive: Boolean = false,
    val role: Role? = null
)

@Serializable
data class Role(
    val _id: String,
    val name: String,
    val permissions: List<String> = emptyList()
)

@Serializable
data class UserListResponse(
    val status: String,
    val results: Int,
    val data: List<OrgUser>
)

@Serializable
data class UserDetailResponse(
    val status: String,
    val data: UserData
)

@Serializable
data class UserData(
    val user: OrgUser
)
