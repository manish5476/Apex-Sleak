package com.apex.mobile.features.organization.model

import com.apex.mobile.features.auth.model.OrganizationMetadata
import kotlinx.serialization.Serializable

/**
 * Mirrors Angular `CreateOrganizationComponent` payload shape closely so we don't miss any keys.
 *
 * TS form fields:
 * - organizationName
 * - uniqueShopId
 * - primaryEmail
 * - primaryPhone
 * - gstNumber
 * - mainBranchName
 * - mainBranchAddress: { street, city, state, zipCode }
 * - ownerName
 * - ownerEmail
 * - ownerPassword
 */
@Serializable
data class CreateOrganizationRequest(
    val organizationName: String,
    val uniqueShopId: String,
    val primaryEmail: String,
    val primaryPhone: String,
    val gstNumber: String? = null,
    val mainBranchName: String,
    val mainBranchAddress: BranchAddress,
    val ownerName: String,
    val ownerEmail: String,
    val ownerPassword: String,
)

@Serializable
data class BranchAddress(
    val street: String,
    val city: String,
    val state: String,
    val zipCode: String,
)

@Serializable
data class OrganizationResponse(
    val status: String,
    val data: OrganizationMetadata
)

@Serializable
data class UpdateOrganizationRequest(
    val organizationName: String? = null,
    val primaryEmail: String? = null,
    val primaryPhone: String? = null,
    val gstNumber: String? = null,
    val mainBranchName: String? = null,
    val mainBranchAddress: BranchAddress? = null,
)
