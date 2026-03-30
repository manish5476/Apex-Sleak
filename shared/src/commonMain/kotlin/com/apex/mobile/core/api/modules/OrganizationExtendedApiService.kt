package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Full [OrganizationService] including ownership and admin org routes (beyond [OrganizationApi]). */
class OrganizationExtendedApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> deleteMyOrganization(body: Any? = null) =
        api.delete<T>(ApexApiPaths.Organization.MY_ORGANIZATION, body)
    suspend inline fun <reified T> rejectMember(body: Any) = api.post<T>(ApexApiPaths.Organization.REJECT_MEMBER, body)
    suspend inline fun <reified T> getAllOrganizations() = api.get<T>(ApexApiPaths.Organization.BASE)
    suspend inline fun <reified T> getOrganizationById(id: String) = api.get<T>(ApexApiPaths.Organization.org(id))
    suspend inline fun <reified T> updateOrganization(id: String, body: Any) = api.patch<T>(ApexApiPaths.Organization.org(id), body)
    suspend inline fun <reified T> deleteOrganization(id: String) = api.delete<T>(ApexApiPaths.Organization.org(id))
    suspend inline fun <reified T> transferOwnership(body: Any) = api.patch<T>(ApexApiPaths.NewOrganization.TRANSFER_OWNERSHIP, body)
    suspend inline fun <reified T> inviteUser(body: Any) = api.post<T>(ApexApiPaths.NewOrganization.INVITE, body)
    suspend inline fun <reified T> removeMember(memberId: String) = api.delete<T>(ApexApiPaths.NewOrganization.member(memberId))
    suspend inline fun <reified T> getActivityLog() = api.get<T>(ApexApiPaths.NewOrganization.ACTIVITY_LOG)
    suspend inline fun <reified T> initiateTransfer(body: Any) = api.post<T>(ApexApiPaths.Ownership.INITIATE, body)
    suspend inline fun <reified T> finalizeTransfer(body: Any) = api.post<T>(ApexApiPaths.Ownership.FINALIZE, body)
}
