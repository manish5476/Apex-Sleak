package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** [MasterService] — master records, bulk, master-types. */
class MasterDataApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> createMaster(body: Any) = api.post<T>(ApexApiPaths.Master.BASE, body)
    suspend inline fun <reified T> getMasters(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Master.BASE, params)
    suspend inline fun <reified T> updateMaster(id: String, body: Any) = api.patch<T>("${ApexApiPaths.Master.BASE}/$id", body)
    suspend inline fun <reified T> deleteMaster(id: String) = api.delete<T>("${ApexApiPaths.Master.BASE}/$id")
    suspend inline fun <reified T> createBulkMasters(body: Any) = api.post<T>(ApexApiPaths.Master.BULK, body)
    suspend inline fun <reified T> bulkUpdateMasters(body: Any) = api.patch<T>(ApexApiPaths.Master.BULK, body)
    suspend inline fun <reified T> bulkDeleteMasters(body: Any) = api.delete<T>(ApexApiPaths.Master.BULK, body)
    suspend inline fun <reified T> createMasterType(body: Any) = api.post<T>(ApexApiPaths.Master.TYPES, body)
    suspend inline fun <reified T> getMasterTypes() = api.get<T>(ApexApiPaths.Master.TYPES)
    suspend inline fun <reified T> updateMasterType(id: String, body: Any) =
        api.patch<T>("${ApexApiPaths.Master.TYPES}/$id", body)
    suspend inline fun <reified T> deleteMasterType(id: String) = api.delete<T>("${ApexApiPaths.Master.TYPES}/$id")
}
