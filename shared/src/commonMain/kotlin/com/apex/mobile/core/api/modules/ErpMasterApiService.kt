package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/**
 * Mirrors Angular [master-api.service.ts]: users, org, branches, invoices, payments, CRM, products,
 * analytics, statements, ledgers, search, AI chat, notes, EMI, chat, master-list, roles, sessions, reconciliation.
 * Prefer AuthApi / AuthRepository for login and token lifecycle.
 */
class ErpMasterApiService(@PublishedApi internal val api: ApexRemoteApi) {

    // Users
    suspend inline fun <reified T> getMe() = api.get<T>(ApexApiPaths.Users.ME)
    suspend inline fun <reified T> updateMyProfile(body: Any) = api.patch<T>(ApexApiPaths.Users.ME, body)
    suspend inline fun <reified T> updateMyPassword(body: Any) = api.patch<T>(ApexApiPaths.Users.UPDATE_MY_PASSWORD, body)
    suspend inline fun <reified T> getAllUsers(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Users.BASE, params)
    suspend inline fun <reified T> createUser(body: Any) = api.post<T>(ApexApiPaths.Users.BASE, body)
    suspend inline fun <reified T> updateUser(id: String, body: Any) = api.patch<T>(ApexApiPaths.Users.user(id), body)
    suspend inline fun <reified T> deleteUser(id: String) = api.delete<T>(ApexApiPaths.Users.user(id))
    suspend inline fun <reified T> searchUsers(query: String) = api.get<T>(ApexApiPaths.Users.SEARCH, mapOf("q" to query))
    suspend inline fun <reified T> activateUser(id: String) = api.patch<T>(ApexApiPaths.Users.activate(id))
    suspend inline fun <reified T> deactivateUser(id: String) = api.patch<T>(ApexApiPaths.Users.deactivate(id))
    suspend inline fun <reified T> getUserActivity(id: String) = api.get<T>(ApexApiPaths.Users.userActivity(id))
    suspend inline fun <reified T> adminUpdateUserPassword(id: String, body: Any) = api.patch<T>(ApexApiPaths.Users.adminPassword(id), body)

    // Organization & branches
    suspend inline fun <reified T> createOrganization(body: Any) = api.post<T>(ApexApiPaths.Organization.CREATE, body)
    suspend inline fun <reified T> getMyOrganization() = api.get<T>(ApexApiPaths.Organization.MY_ORGANIZATION)
    suspend inline fun <reified T> updateMyOrganization(body: Any) = api.patch<T>(ApexApiPaths.Organization.MY_ORGANIZATION, body)
    suspend inline fun <reified T> getPendingMembers() = api.get<T>(ApexApiPaths.Organization.PENDING_MEMBERS)
    suspend inline fun <reified T> approveMember(body: Any) = api.post<T>(ApexApiPaths.Organization.APPROVE_MEMBER, body)
    suspend inline fun <reified T> transferOwnership(body: Any) = api.patch<T>(ApexApiPaths.NewOrganization.TRANSFER_OWNERSHIP, body)
    suspend inline fun <reified T> inviteUser(body: Any) = api.post<T>(ApexApiPaths.NewOrganization.INVITE, body)
    suspend inline fun <reified T> removeMember(memberId: String) = api.delete<T>(ApexApiPaths.NewOrganization.member(memberId))
    suspend inline fun <reified T> getOrgActivityLog() = api.get<T>(ApexApiPaths.NewOrganization.ACTIVITY_LOG)
    suspend inline fun <reified T> getAllBranches(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Branches.BASE, params)
    suspend inline fun <reified T> getMyBranches() = api.get<T>(ApexApiPaths.Branches.MY)
    suspend inline fun <reified T> createBranch(body: Any) = api.post<T>(ApexApiPaths.Branches.BASE, body)
    suspend inline fun <reified T> updateBranch(id: String, body: Any) = api.patch<T>(ApexApiPaths.Branches.branch(id), body)
    suspend inline fun <reified T> deleteBranch(id: String) = api.delete<T>(ApexApiPaths.Branches.branch(id))

    // Invoices
    suspend inline fun <reified T> getAllInvoices(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Invoices.BASE, params)
    suspend inline fun <reified T> createInvoice(body: Any) = api.post<T>(ApexApiPaths.Invoices.BASE, body)
    suspend inline fun <reified T> getInvoiceById(id: String) = api.get<T>(ApexApiPaths.Invoices.invoice(id))
    suspend inline fun <reified T> updateInvoice(id: String, body: Any) = api.patch<T>(ApexApiPaths.Invoices.invoice(id), body)
    suspend inline fun <reified T> deleteInvoice(id: String) = api.delete<T>(ApexApiPaths.Invoices.invoice(id))
    suspend inline fun <reified T> validateInvoiceNumber(number: String) = api.get<T>(ApexApiPaths.Invoices.validateNumber(number))
    suspend inline fun <reified T> bulkUpdateInvoiceStatus(body: Any) = api.patch<T>(ApexApiPaths.Invoices.BULK_STATUS, body)
    suspend inline fun <reified T> getInvoiceProfitSummary(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Invoices.PROFIT_SUMMARY, params)
    suspend inline fun <reified T> getInvoiceHistory(id: String) = api.get<T>(ApexApiPaths.Invoices.history(id))
    suspend inline fun <reified T> emailInvoice(id: String) = api.post<T>(ApexApiPaths.Invoices.pdfEmail(id))

    // Payments
    suspend inline fun <reified T> getAllPayments(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Payments.BASE, params)
    suspend inline fun <reified T> createPayment(body: Any) = api.post<T>(ApexApiPaths.Payments.BASE, body)
    suspend inline fun <reified T> getPaymentById(id: String) = api.get<T>(ApexApiPaths.Payments.payment(id))

    // Customers
    suspend inline fun <reified T> getAllCustomers(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Customers.BASE, params)
    suspend inline fun <reified T> createCustomer(body: Any) = api.post<T>(ApexApiPaths.Customers.BASE, body)
    suspend inline fun <reified T> updateCustomer(id: String, body: Any) = api.patch<T>(ApexApiPaths.Customers.customer(id), body)
    suspend inline fun <reified T> deleteCustomer(id: String) = api.delete<T>(ApexApiPaths.Customers.customer(id))
    suspend inline fun <reified T> searchCustomers(query: String) = api.get<T>(ApexApiPaths.Customers.SEARCH, mapOf("q" to query))
    suspend inline fun <reified T> checkCustomerDuplicate(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Customers.CHECK_DUPLICATE, params)
    suspend inline fun <reified T> bulkUpdateCustomers(body: Any) = api.post<T>(ApexApiPaths.Customers.BULK_UPDATE, body)

    // Suppliers
    suspend inline fun <reified T> getAllSuppliers(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Suppliers.BASE, params)
    suspend inline fun <reified T> createSupplier(body: Any) = api.post<T>(ApexApiPaths.Suppliers.BASE, body)
    suspend inline fun <reified T> updateSupplier(id: String, body: Any) = api.patch<T>(ApexApiPaths.Suppliers.supplier(id), body)
    suspend inline fun <reified T> deleteSupplier(id: String) = api.delete<T>(ApexApiPaths.Suppliers.supplier(id))
    suspend inline fun <reified T> searchSuppliers(query: String) = api.get<T>(ApexApiPaths.Suppliers.SEARCH, mapOf("q" to query))

    // Products
    suspend inline fun <reified T> getAllProducts(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Products.BASE, params)
    suspend inline fun <reified T> createProduct(body: Any) = api.post<T>(ApexApiPaths.Products.BASE, body)
    suspend inline fun <reified T> getProductById(id: String) = api.get<T>(ApexApiPaths.Products.product(id))
    suspend inline fun <reified T> updateProduct(id: String, body: Any) = api.patch<T>(ApexApiPaths.Products.product(id), body)
    suspend inline fun <reified T> deleteProduct(id: String) = api.delete<T>(ApexApiPaths.Products.product(id))
    suspend inline fun <reified T> searchProducts(query: String) = api.get<T>(ApexApiPaths.Products.SEARCH, mapOf("q" to query))
    suspend inline fun <reified T> adjustStock(id: String, body: Any) = api.post<T>(ApexApiPaths.Products.stockAdjust(id), body)
    suspend inline fun <reified T> bulkImportProducts(body: Any) = api.post<T>(ApexApiPaths.Products.BULK_IMPORT, body)

    // Analytics & statements & ledgers
    suspend inline fun <reified T> getDashboardOverview(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.DASHBOARD, params)
    suspend inline fun <reified T> getFinancialReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.FINANCIALS, params)
    suspend inline fun <reified T> getSalesForecast(branchId: String) = api.get<T>(ApexApiPaths.Analytics.FORECAST, mapOf("branchId" to branchId))
    suspend inline fun <reified T> getProfitAndLoss(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Statements.PL, params)
    suspend inline fun <reified T> getBalanceSheet(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Statements.BALANCE_SHEET, params)
    suspend inline fun <reified T> getAllLedgers(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Ledgers.BASE, params)
    suspend inline fun <reified T> getCustomerLedger(customerId: String) = api.get<T>(ApexApiPaths.Ledgers.customer(customerId))
    suspend inline fun <reified T> getSupplierLedger(supplierId: String) = api.get<T>(ApexApiPaths.Ledgers.supplier(supplierId))

    suspend inline fun <reified T> globalSearch(query: String) = api.get<T>(ApexApiPaths.Search.GLOBAL, mapOf("q" to query))
    suspend inline fun <reified T> aiAgentChat(body: Any) = api.post<T>(ApexApiPaths.AiAgent.CHAT, body)

    suspend inline fun <reified T> getAllNotes() = api.get<T>(ApexApiPaths.Notes.BASE)
    suspend inline fun <reified T> createNote(body: Any) = api.post<T>(ApexApiPaths.Notes.BASE, body)
    suspend inline fun <reified T> getCalendarSummary() = api.get<T>(ApexApiPaths.Notes.CALENDAR_SUMMARY)

    suspend inline fun <reified T> getAllEmis(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Emi.BASE, params)
    suspend inline fun <reified T> createEmiPlan(body: Any) = api.post<T>(ApexApiPaths.Emi.BASE, body)
    suspend inline fun <reified T> payEmiInstallment(body: Any) = api.patch<T>(ApexApiPaths.Emi.PAY, body)

    suspend inline fun <reified T> createChannel(body: Any) = api.post<T>(ApexApiPaths.Chat.CHANNELS, body)
    suspend inline fun <reified T> getChannels() = api.get<T>(ApexApiPaths.Chat.CHANNELS)
    suspend inline fun <reified T> getChannelMessages(channelId: String) = api.get<T>(ApexApiPaths.Chat.messages(channelId))

    suspend inline fun <reified T> getMasterListByType(type: String) = api.get<T>(ApexApiPaths.MasterList.BASE, mapOf("type" to type))
    suspend inline fun <reified T> getRoles() = api.get<T>(ApexApiPaths.Roles.BASE)
    suspend inline fun <reified T> createRole(body: Any) = api.post<T>(ApexApiPaths.Roles.BASE, body)
    suspend inline fun <reified T> updateRole(roleId: String, body: Any) = api.patch<T>(ApexApiPaths.Roles.role(roleId), body)
    suspend inline fun <reified T> deleteRole(roleId: String) = api.delete<T>(ApexApiPaths.Roles.role(roleId))

    suspend inline fun <reified T> getAuthSessions() = api.get<T>(ApexApiPaths.Auth.SESSIONS)
    suspend inline fun <reified T> terminateAuthSession(sessionId: String) =
        api.delete<T>(ApexApiPaths.Auth.session(sessionId))

    suspend inline fun <reified T> getProfitabilityReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.PROFITABILITY, params)
    suspend inline fun <reified T> getCashFlowReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.CASH_FLOW, params)
    suspend inline fun <reified T> getDebtorAgingReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.DEBTOR_AGING, params)
    suspend inline fun <reified T> getTaxReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.TAX_REPORT, params)
    suspend inline fun <reified T> getStaffPerformance(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.STAFF_PERFORMANCE, params)
    suspend inline fun <reified T> getPeakBusinessHours(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.PEAK_HOURS, params)
    suspend inline fun <reified T> getDeadStockReport(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.DEAD_STOCK, params)
    suspend inline fun <reified T> getStockPredictions(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.STOCK_PREDICTIONS, params)
    suspend inline fun <reified T> getCustomerSegmentation() = api.get<T>(ApexApiPaths.Analytics.CUSTOMER_SEGMENTATION)
    suspend inline fun <reified T> getSecurityAuditLog(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Analytics.SECURITY_AUDIT, params)

    suspend inline fun <reified T> getMySessions() = api.get<T>(ApexApiPaths.Sessions.ME)
    suspend inline fun <reified T> getAllSessions(params: Map<String, String?> = emptyMap()) = api.get<T>(ApexApiPaths.Sessions.BASE, params)
    suspend inline fun <reified T> revokeSession(sessionId: String) = api.patch<T>(ApexApiPaths.Sessions.revoke(sessionId))
    suspend inline fun <reified T> revokeAllOtherSessions() = api.patch<T>(ApexApiPaths.Sessions.REVOKE_ALL)

    suspend inline fun <reified T> getReconciliationTopMismatches() = api.get<T>(ApexApiPaths.Reconciliation.TOP)
    suspend inline fun <reified T> getReconciliationDetail() = api.get<T>(ApexApiPaths.Reconciliation.DETAIL)
}
