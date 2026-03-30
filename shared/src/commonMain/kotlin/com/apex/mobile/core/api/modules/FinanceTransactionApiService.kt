package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Financial and transaction endpoints (ledgers, statements, party transactions). */
class FinanceTransactionApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getAllLedgers(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Ledgers.BASE, params)
    suspend inline fun <reified T> getCustomerLedger(customerId: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Ledgers.customer(customerId), params)
    suspend inline fun <reified T> getSupplierLedger(supplierId: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Ledgers.supplier(supplierId), params)
    suspend inline fun <reified T> getOrgLedgerSummary(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Ledgers.SUMMARY_ORG, params)
    suspend inline fun <reified T> getLedgerById(id: String) = api.get<T>(ApexApiPaths.Ledgers.ledger(id))
    suspend inline fun <reified T> deleteLedger(id: String) = api.delete<T>(ApexApiPaths.Ledgers.ledger(id))
    suspend inline fun <reified T> getProfitAndLoss(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Statements.PL, params)
    suspend inline fun <reified T> getBalanceSheet(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Statements.BALANCE_SHEET, params)
    suspend inline fun <reified T> getTrialBalance(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Statements.TRIAL_BALANCE, params)

    suspend inline fun <reified T> getAllTransactions(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Transactions.BASE, params)
    suspend inline fun <reified T> getCustomerTransactions(customerId: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.PartyTransactions.customerTx(customerId), params)
    suspend inline fun <reified T> getSupplierTransactions(supplierId: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.PartyTransactions.supplierTx(supplierId), params)
    suspend inline fun <reified T> getLogs(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Logs.BASE, params)
}

/** Automation, internal feed, and party-transactions v2. */
class AutomationFeedPartyTxApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getAutomations(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Automation.BASE, params)
    suspend inline fun <reified T> createAutomation(body: Any) = api.post<T>(ApexApiPaths.Automation.BASE, body)
    suspend inline fun <reified T> getAutomationById(id: String) = api.get<T>(ApexApiPaths.Automation.item(id))
    suspend inline fun <reified T> updateAutomation(id: String, body: Any) = api.patch<T>(ApexApiPaths.Automation.item(id), body)
    suspend inline fun <reified T> deleteAutomation(id: String) = api.delete<T>(ApexApiPaths.Automation.item(id))
    suspend inline fun <reified T> registerWebhook(body: Any) = api.post<T>(ApexApiPaths.Automation.WEBHOOKS, body)
    suspend inline fun <reified T> triggerAutomation(id: String, body: Any? = null) =
        api.post<T>(ApexApiPaths.Automation.trigger(id), body)

    suspend inline fun <reified T> getFeed(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Feed.BASE, params)
    suspend inline fun <reified T> createFeedPost(body: Any) = api.post<T>(ApexApiPaths.Feed.BASE, body)
    suspend inline fun <reified T> deleteFeedPost(id: String) = api.delete<T>(ApexApiPaths.Feed.post(id))
    suspend inline fun <reified T> reactToPost(id: String, reaction: String) =
        api.post<T>(ApexApiPaths.Feed.react(id), mapOf("reaction" to reaction))

    suspend inline fun <reified T> getPartyTransactionsV2(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.PartyTransactionsV2.BASE, params)
    suspend inline fun <reified T> createPartyTransactionV2(body: Any) =
        api.post<T>(ApexApiPaths.PartyTransactionsV2.BASE, body)
    suspend inline fun <reified T> getPartyTransactionV2ById(id: String) =
        api.get<T>(ApexApiPaths.PartyTransactionsV2.tx(id))
    suspend inline fun <reified T> updatePartyTransactionV2(id: String, body: Any) =
        api.patch<T>(ApexApiPaths.PartyTransactionsV2.tx(id), body)
    suspend inline fun <reified T> deletePartyTransactionV2(id: String) =
        api.delete<T>(ApexApiPaths.PartyTransactionsV2.tx(id))
    suspend inline fun <reified T> settlePartyTransactionV2(id: String, body: Any) =
        api.post<T>(ApexApiPaths.PartyTransactionsV2.settle(id), body)
}

/** System admin: logs, reconciliation summary, analytics export, org branding. */
class SystemAdminApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getSystemLogs(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Logs.BASE, params)
    suspend inline fun <reified T> getAuditTrail(userId: String) =
        api.get<T>(ApexApiPaths.Logs.AUDIT, mapOf("userId" to userId))
    suspend inline fun <reified T> getReconciliationSummary(dateRange: Map<String, String?>) =
        api.get<T>(ApexApiPaths.Reconciliation.SUMMARY, dateRange)
    suspend inline fun <reified T> exportSalesAnalytics(format: String) =
        api.get<T>(ApexApiPaths.Analytics.EXPORT_SALES, mapOf("format" to format))
    suspend inline fun <reified T> updateBranding(body: Any) =
        api.patch<T>(ApexApiPaths.Organization.EXTRAS_BRANDING, body)
}

/** Announcements CRUD surface. */
class AnnouncementApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getAll() = api.get<T>(ApexApiPaths.Announcements.BASE)
    suspend inline fun <reified T> create(body: Any) = api.post<T>(ApexApiPaths.Announcements.BASE, body)
    suspend inline fun <reified T> deleteAnnouncement(id: String) =
        api.delete<T>("${ApexApiPaths.Announcements.BASE}/$id")
}
