package com.apex.mobile.features.auth.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val email: String,
    val password: String,
    val uniqueShopId: String,
    val forceLogout: Boolean? = null
)

@Serializable
data class SignupRequest(
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    val uniqueShopId: String
)

@Serializable
data class Role(
    val _id: String,
    val name: String,
    val permissions: List<String>,
    val isSuperAdmin: Boolean
)

@Serializable
data class User(
    val _id: String,
    val name: String,
    val email: String,
    val phone: String,
    val organizationId: String,
    val role: Role? = null,
    val isOwner: Boolean,
    val isSuperAdmin: Boolean,
    val status: String,
    val emailVerified: Boolean
)

@Serializable
data class Session(
    val _id: String
)

@Serializable
data class OrganizationMetadata(
    val id: String,
    val name: String,
    val uniqueShopId: String
)

@Serializable
data class LoginResponseData(
    val user: User,
    val session: Session,
    val organization: OrganizationMetadata? = null
)

@Serializable
data class LoginResponse(
    val status: String,
    val token: String,
    val refreshToken: String? = null,
    val data: LoginResponseData,
)

@Serializable
data class ForgotPasswordRequest(val email: String)

@Serializable
data class SimpleStatusResponse(
    val status: String,
    val message: String? = null,
)

@Serializable
data class VerifyTokenResponse(
    val status: String,
    val data: LoginResponseData,
)

@Serializable
data class SignupResponseData(
    val email: String,
    val name: String,
    val status: String
)

@Serializable
data class SignupResponse(
    val status: String,
    val message: String,
    val data: SignupResponseData
)
