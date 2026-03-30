package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Extra [UserManagementService] routes (devices, photo upload = JSON/multipart as needed). */
class UserManagementApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getMyDevices() = api.get<T>(ApexApiPaths.Users.ME_DEVICES)
    suspend inline fun <reified T> revokeDevice(sessionId: String) = api.delete<T>("${ApexApiPaths.Users.ME_DEVICES}/$sessionId")
    suspend inline fun <reified T> toggleStatus(body: Any) = api.patch<T>(ApexApiPaths.Users.TOGGLE_STATUS, body)
    suspend inline fun <reified T> uploadProfilePhoto(body: Any) = api.patch<T>(ApexApiPaths.Users.ME_PHOTO, body)
}
