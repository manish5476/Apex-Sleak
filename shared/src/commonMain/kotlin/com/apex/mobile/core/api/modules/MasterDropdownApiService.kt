package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** [MasterDropdownService] — `/v1/dropdowns/:endpoint`. */
class MasterDropdownApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getDropdown(
        endpoint: String,
        search: String = "",
        page: Int = 1,
        searchField: String? = null,
        labelField: String? = null,
        includeIds: List<String>? = null,
    ): T {
        val q = buildMap<String, String?> {
            put("page", page.toString())
            put("limit", "50")
            if (search.isNotEmpty()) put("search", search)
            if (!searchField.isNullOrBlank()) put("searchField", searchField)
            if (!labelField.isNullOrBlank()) put("labelField", labelField)
            if (!includeIds.isNullOrEmpty()) put("includeIds", includeIds.joinToString(","))
        }
        return api.get("${ApexApiPaths.Dropdowns.BASE}/$endpoint".trimEnd('/'), q)
    }
}
