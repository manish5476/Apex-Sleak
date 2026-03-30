package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** [PurchaseService] + [AssetsService]. Multipart create/update use JSON bodies on mobile or extend with Ktor multipart. */
class PurchaseApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getAllPurchases(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Purchases.BASE, params)
    suspend inline fun <reified T> getPurchaseById(id: String) = api.get<T>(ApexApiPaths.Purchases.purchase(id))
    /** Prefer multipart on mobile when adding file fields — see Ktor [io.ktor.client.request.forms]. */
    suspend inline fun <reified T> createPurchase(body: Any) = api.post<T>(ApexApiPaths.Purchases.BASE, body)
    suspend inline fun <reified T> updatePurchase(id: String, body: Any) = api.patch<T>(ApexApiPaths.Purchases.purchase(id), body)
    suspend inline fun <reified T> deletePurchase(id: String) = api.delete<T>(ApexApiPaths.Purchases.purchase(id))
    suspend inline fun <reified T> updateStatus(id: String, body: Any) = api.patch<T>(ApexApiPaths.Purchases.status(id), body)
    suspend inline fun <reified T> bulkUpdate(body: Any) = api.patch<T>(ApexApiPaths.Purchases.BULK_UPDATE, body)
    suspend inline fun <reified T> addAttachments(id: String, body: Any) = api.post<T>(ApexApiPaths.Purchases.attachments(id), body)
    suspend inline fun <reified T> deleteAttachment(purchaseId: String, fileIndex: Int) =
        api.delete<T>(ApexApiPaths.Purchases.attachment(purchaseId, fileIndex))
    suspend inline fun <reified T> recordPayment(id: String, body: Any) = api.post<T>(ApexApiPaths.Purchases.payments(id), body)
    suspend inline fun <reified T> getPaymentHistory(id: String) = api.get<T>(ApexApiPaths.Purchases.payments(id))
    suspend inline fun <reified T> deletePayment(purchaseId: String, paymentId: String) =
        api.delete<T>(ApexApiPaths.Purchases.payment(purchaseId, paymentId))
    suspend inline fun <reified T> cancelPurchase(id: String, reason: String) =
        api.post<T>(ApexApiPaths.Purchases.cancel(id), mapOf("reason" to reason))
    suspend inline fun <reified T> partialReturn(id: String, body: Any) = api.post<T>(ApexApiPaths.Purchases.returnOrder(id), body)
    suspend inline fun <reified T> getAllReturns(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Purchases.RETURNS, params)
    suspend inline fun <reified T> getReturnById(id: String) = api.get<T>(ApexApiPaths.Purchases.returnById(id))
    suspend inline fun <reified T> getAnalytics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Purchases.ANALYTICS, params)
    suspend inline fun <reified T> getPendingPayments(days: Int = 30) =
        api.get<T>(ApexApiPaths.Purchases.PENDING_PAYMENTS, mapOf("days" to days.toString()))
}

class AssetsApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getAllAssets(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Assets.BASE, params)
    suspend inline fun <reified T> getMyAssetsStat() = api.get<T>("${ApexApiPaths.Assets.BASE}/stats")
    suspend inline fun <reified T> deleteAsset(id: String) = api.delete<T>("${ApexApiPaths.Assets.BASE}/$id")
}
