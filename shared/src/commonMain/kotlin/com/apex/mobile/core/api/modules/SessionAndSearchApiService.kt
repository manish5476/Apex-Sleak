package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Aligns with Angular session.service.ts under `/v1/sessions/...`. */
class SessionApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getMySessions() = api.get<T>(ApexApiPaths.Sessions.ME)
    suspend inline fun <reified T> getAllSessions(filter: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Sessions.BASE, filter)
    suspend inline fun <reified T> revokeSession(sessionId: String) =
        api.patch<T>(ApexApiPaths.Sessions.revoke(sessionId))
    suspend inline fun <reified T> deleteSession(sessionId: String) =
        api.delete<T>(ApexApiPaths.Sessions.session(sessionId))
    suspend inline fun <reified T> bulkDeleteSessions(body: Any) =
        api.delete<T>(ApexApiPaths.Sessions.BULK_DELETE, body)
    suspend inline fun <reified T> revokeAllOthers() =
        api.patch<T>(ApexApiPaths.Sessions.REVOKE_ALL)
}

class GlobalSearchApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> globalSearch(query: String, extra: Map<String, String?> = emptyMap()) =
        api.get<T>(
            ApexApiPaths.Search.GLOBAL,
            buildMap {
                put("q", query)
                putAll(extra)
            },
        )
}
