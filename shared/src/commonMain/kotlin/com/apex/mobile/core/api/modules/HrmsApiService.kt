package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/**
 * Covers all Angular [HRMSService] routes under `/v1/hrms/...` via path-relative helpers.
 * Example: `hrmsGet("departments/${id}")`, `hrmsPost("leave-requests", body)`.
 */
class HrmsApiService(@PublishedApi internal val api: ApexRemoteApi) {
    @PublishedApi internal val root = ApexApiPaths.Hrms.BASE

    suspend inline fun <reified T> hrmsGet(pathAfterRoot: String, query: Map<String, String?> = emptyMap()): T {
        val p = pathAfterRoot.trim('/')
        return api.get("$root/$p", query)
    }

    suspend inline fun <reified T> hrmsPost(pathAfterRoot: String, body: Any? = null): T {
        val p = pathAfterRoot.trim('/')
        return api.post("$root/$p", body)
    }

    suspend inline fun <reified T> hrmsPatch(pathAfterRoot: String, body: Any? = null): T {
        val p = pathAfterRoot.trim('/')
        return api.patch("$root/$p", body)
    }

    suspend inline fun <reified T> hrmsPut(pathAfterRoot: String, body: Any? = null): T {
        val p = pathAfterRoot.trim('/')
        return api.put("$root/$p", body)
    }

    suspend inline fun <reified T> hrmsDelete(pathAfterRoot: String, body: Any? = null): T {
        val p = pathAfterRoot.trim('/')
        return api.delete("$root/$p", body)
    }
}
