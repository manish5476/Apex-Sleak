package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** [ChatHttpService] / chat HTTP. */
class ChatHttpApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> postMessage(body: Any) = api.post<T>(ApexApiPaths.Chat.MESSAGES, body)
    suspend inline fun <reified T> createChannel(body: Any) = api.post<T>(ApexApiPaths.Chat.CHANNELS, body)
    suspend inline fun <reified T> leaveChannel(channelId: String) = api.post<T>(ApexApiPaths.Chat.leave(channelId))
    suspend inline fun <reified T> addMember(channelId: String, body: Any) =
        api.post<T>(ApexApiPaths.Chat.addMember(channelId), body)
    suspend inline fun <reified T> removeMember(channelId: String, userId: String) =
        api.delete<T>(ApexApiPaths.Chat.removeMember(channelId, userId))
    suspend inline fun <reified T> uploadChat(body: Any) = api.post<T>(ApexApiPaths.Chat.UPLOAD, body)
    suspend inline fun <reified T> deleteMessage(messageId: String) = api.delete<T>(ApexApiPaths.Chat.message(messageId))
    suspend inline fun <reified T> patchMessage(messageId: String, body: Any) =
        api.patch<T>(ApexApiPaths.Chat.message(messageId), body)
    suspend inline fun <reified T> getChannels() = api.get<T>(ApexApiPaths.Chat.CHANNELS)
    suspend inline fun <reified T> getChannelMessages(channelId: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Chat.messages(channelId), params)
}

/** [NotificationService] HTTP + [NotificationApiService]. */
class NotificationsHttpApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> loadNotificationsList() = api.get<T>(ApexApiPaths.Notifications.BASE)
    suspend inline fun <reified T> getMyNotificationsApi() = api.get<T>(ApexApiPaths.Notifications.MY)
    suspend inline fun <reified T> markAsRead(id: String) = api.patch<T>(ApexApiPaths.Notifications.read(id))
    suspend inline fun <reified T> markMultipleAsRead(body: Any) = api.patch<T>(ApexApiPaths.Notifications.MARK_READ, body)
    suspend inline fun <reified T> markAllAsRead() = api.patch<T>(ApexApiPaths.Notifications.MARK_ALL_READ)
    suspend inline fun <reified T> markAllReadAlt() = api.patch<T>(ApexApiPaths.Notifications.READ_ALL_API)
}

/** [ApiService] master-list section. */
class MasterListApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getMasterList(filters: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.MasterList.BASE, filters)
    suspend inline fun <reified T> permissions() = api.get<T>(ApexApiPaths.MasterList.PERMISSIONS)
    suspend inline fun <reified T> getSpecificList(typeName: String, filters: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.MasterList.LIST, filters + mapOf("type" to typeName))
    suspend inline fun <reified T> getFilterOptions(type: String) =
        api.get<T>(ApexApiPaths.MasterList.FILTER_OPTIONS, mapOf("type" to type))
    suspend inline fun <reified T> getQuickStats(period: String = "month") =
        api.get<T>(ApexApiPaths.MasterList.QUICK_STATS, mapOf("period" to period))
    suspend inline fun <reified T> getEntityDetails(type: String, id: String) =
        api.get<T>(ApexApiPaths.MasterList.details(type, id))
}
