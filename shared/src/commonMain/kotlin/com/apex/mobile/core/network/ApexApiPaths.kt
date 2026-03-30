package com.apex.mobile.core.network

/**
 * HTTP path constants under [com.apex.mobile.core.config.AppEnvironment.apiUrl],
 * aligned with Angular [BaseApiService] (`src/app/core/services/base-api.service.ts`),
 * [ApiService] (`api.ts`), [master-api.service.ts], and feature services.
 * Use with [ApexRemoteApi] for calls; add new paths here when the web app gains routes.
 */
object ApexApiPaths {
    const val V1 = "api/v1"

    object Auth {
        const val LOGIN = "$V1/auth/login"
        const val SIGNUP = "$V1/auth/signup"
        const val LOGOUT = "$V1/auth/logout"
        const val LOGOUT_ALL = "$V1/auth/logout-all"
        /** Angular + cookie refresh; mobile may use Bearer instead—backend must accept one of them. */
        const val REFRESH_TOKEN = "$V1/auth/refresh-token"
        const val VERIFY_TOKEN = "$V1/auth/verify-token"
        const val FORGOT_PASSWORD = "$V1/auth/forgotPassword"
        fun resetPassword(token: String) = "$V1/auth/resetPassword/$token"
        const val SEND_VERIFICATION_EMAIL = "$V1/auth/send-verification-email"
        fun verifyEmail(token: String) = "$V1/auth/verify-email/$token"
        const val SESSIONS = "$V1/auth/sessions"
        fun session(id: String) = "$V1/auth/sessions/$id"
    }

    object Users {
        const val ME = "$V1/users/me"
        const val ME_PERMISSIONS = "$V1/users/me/permissions"
        const val ME_DEVICES = "$V1/users/me/devices"
        const val BASE = "$V1/users"
        const val SEARCH = "$V1/users/search"
        const val HIERARCHY = "$V1/users/hierarchy"
        const val TOGGLE_BLOCK = "$V1/users/toggle-block"
        const val TOGGLE_STATUS = "$V1/users/togglestatus"
        const val UPDATE_MY_PASSWORD = "$V1/users/updateMyPassword"
        fun user(id: String) = "$V1/users/$id"
        fun userActivity(id: String) = "$V1/users/$id/activity"
        fun activate(id: String) = "$V1/users/$id/activate"
        fun deactivate(id: String) = "$V1/users/$id/deactivate"
        fun adminPassword(id: String) = "$V1/users/$id/password"
        fun adminPhoto(id: String) = "$V1/users/$id/photo"
        const val ME_PHOTO = "$V1/users/me/photo"
    }

    object Roles {
        const val BASE = "$V1/roles"
        fun role(id: String) = "$V1/roles/$id"
    }

    object Organization {
        const val CREATE = "$V1/organization/create"
        const val MY_ORGANIZATION = "$V1/organization/my-organization"
        const val PENDING_MEMBERS = "$V1/organization/pending-members"
        const val APPROVE_MEMBER = "$V1/organization/approve-member"
        const val REJECT_MEMBER = "$V1/organization/reject-member"
        const val BASE = "$V1/organization"
        const val EXTRAS_BRANDING = "$V1/organization/extras/branding"
        fun org(id: String) = "$V1/organization/$id"
    }

    object NewOrganization {
        const val TRANSFER_OWNERSHIP = "$V1/neworganization/transfer-ownership"
        const val INVITE = "$V1/neworganization/invite"
        const val ACTIVITY_LOG = "$V1/neworganization/activity-log"
        fun member(memberId: String) = "$V1/neworganization/members/$memberId"
    }

    object Ownership {
        const val BASE = "$V1/ownership"
        const val INITIATE = "$V1/ownership/initiate"
        const val FINALIZE = "$V1/ownership/finalize"
    }

    object Branches {
        const val BASE = "$V1/branches"
        const val MY = "$V1/branches/my-branches"
        fun branch(id: String) = "$V1/branches/$id"
    }

    object Invoices {
        const val BASE = "$V1/invoices"
        fun invoice(id: String) = "$V1/invoices/$id"
        const val VALIDATE_NUMBER = "$V1/invoices/validate-number"
        fun validateNumber(number: String) = "$V1/invoices/validate-number/$number"
        const val BULK_STATUS = "$V1/invoices/bulk-status"
        const val PROFIT_SUMMARY = "$V1/invoices/profit-summary"
        fun history(id: String) = "$V1/invoices/$id/history"
        fun pdfEmail(id: String) = "$V1/invoices/pdf/$id/email"
        fun pdfDownload(id: String) = "$V1/invoices/pdf/$id/download"
        const val EXPORT = "$V1/invoices/export"
    }

    object Payments {
        const val BASE = "$V1/payments"
        fun payment(id: String) = "$V1/payments/$id"
        fun receiptDownload(id: String) = "$V1/payments/$id/receipt/download"
    }

    object Customers {
        const val BASE = "$V1/customers"
        const val SEARCH = "$V1/customers/search"
        const val CHECK_DUPLICATE = "$V1/customers/check-duplicate"
        const val BULK_UPDATE = "$V1/customers/bulk-update"
        fun customer(id: String) = "$V1/customers/$id"
        fun upload(id: String) = "$V1/customers/$id/upload"
    }

    object Suppliers {
        const val BASE = "$V1/suppliers"
        const val SEARCH = "$V1/suppliers/search"
        fun supplier(id: String) = "$V1/suppliers/$id"
    }

    object Products {
        const val BASE = "$V1/products"
        const val SEARCH = "$V1/products/search"
        const val BULK_IMPORT = "$V1/products/bulk-import"
        fun product(id: String) = "$V1/products/$id"
        fun stockAdjust(id: String) = "$V1/products/$id/stock-adjust"
        fun upload(id: String) = "$V1/products/$id/upload"
    }

    object Analytics {
        const val BASE = "$V1/analytics"
        const val DASHBOARD = "$V1/analytics/dashboard"
        const val BRANCH_COMPARISON = "$V1/analytics/branch-comparison"
        const val FINANCIALS = "$V1/analytics/financials"
        const val CASH_FLOW = "$V1/analytics/cash-flow"
        const val CUSTOMER_INTELLIGENCE = "$V1/analytics/customer-intelligence"
        const val CUSTOMER_SEGMENTATION = "$V1/analytics/customer-segmentation"
        const val CUSTOMER_LTV = "$V1/analytics/customer-ltv"
        const val PRODUCT_PERFORMANCE = "$V1/analytics/product-performance"
        const val DEAD_STOCK = "$V1/analytics/dead-stock"
        const val CATEGORY_PERFORMANCE = "$V1/analytics/category-performance"
        const val OPERATIONAL_METRICS = "$V1/analytics/operational-metrics"
        const val STAFF_PERFORMANCE = "$V1/analytics/staff-performance"
        const val PEAK_HOURS = "$V1/analytics/peak-hours"
        const val TIME_ANALYTICS = "$V1/analytics/time-analytics"
        const val FORECAST = "$V1/analytics/forecast"
        const val PREDICTIVE = "$V1/analytics/predictive-analytics"
        const val EMI = "$V1/analytics/emi-analytics"
        const val ALERTS_REALTIME = "$V1/analytics/alerts/realtime"
        const val CRITICAL_ALERTS = "$V1/analytics/critical-alerts"
        const val SECURITY_AUDIT = "$V1/analytics/security-audit"
        const val COMPLIANCE = "$V1/analytics/compliance-dashboard"
        const val HEALTH_DATA = "$V1/analytics/health/data"
        const val INVENTORY_HEALTH = "$V1/analytics/inventory-health"
        const val CHURN_RISK = "$V1/analytics/churn-risk"
        const val MARKET_BASKET = "$V1/analytics/market-basket"
        const val PAYMENT_BEHAVIOR = "$V1/analytics/payment-behavior"
        const val CUSTOMER_INSIGHTS = "$V1/analytics/customer-insights"
        const val PROFITABILITY = "$V1/analytics/profitability"
        const val DEBTOR_AGING = "$V1/analytics/debtor-aging"
        const val TAX_REPORT = "$V1/analytics/tax-report"
        const val STOCK_PREDICTIONS = "$V1/analytics/stock-predictions"
        const val EXPORT = "$V1/analytics/export"
        const val EXPORT_SALES = "$V1/analytics/export/sales"
    }

    object Chart {
        const val FINANCIAL_TREND = "$V1/chart/financial-trend"
        const val SALES_DISTRIBUTION = "$V1/chart/sales-distribution"
        const val BRANCH_RADAR = "$V1/chart/branch-radar"
        const val ORDER_FUNNEL = "$V1/chart/order-funnel"
    }

    object Statements {
        const val PL = "$V1/statements/pl"
        const val BALANCE_SHEET = "$V1/statements/balance-sheet"
        const val TRIAL_BALANCE = "$V1/statements/trial-balance"
        const val EXPORT = "$V1/statements/export"
    }

    object Ledgers {
        const val BASE = "$V1/ledgers"
        const val SUMMARY_ORG = "$V1/ledgers/summary/org"
        fun ledger(id: String) = "$V1/ledgers/$id"
        fun customer(customerId: String) = "$V1/ledgers/customer/$customerId"
        fun supplier(supplierId: String) = "$V1/ledgers/supplier/$supplierId"
        const val EXPORT = "$V1/ledgers/export"
    }

    object Transactions {
        const val BASE = "$V1/transactions"
        const val EXPORT = "$V1/transactions/export"
    }

    object PartyTransactions {
        fun customerTx(customerId: String) = "$V1/partytransactions/customers/$customerId/transactions"
        fun supplierTx(supplierId: String) = "$V1/partytransactions/suppliers/$supplierId/transactions"
    }

    object Logs {
        const val BASE = "$V1/logs"
        const val AUDIT = "$V1/logs/audit"
    }

    object Search {
        const val GLOBAL = "$V1/search/global"
    }

    object AiAgent {
        const val CHAT = "$V1/ai-agent/chat"
    }

    object Notes {
        const val BASE = "$V1/notes"
        const val CALENDAR_SUMMARY = "$V1/notes/calendar-summary"
        fun organizationAll() = "$V1/notes/organization/all"
    }

    object Emi {
        const val BASE = "$V1/emi"
        const val PAY = "$V1/emi/pay"
    }

    object Chat {
        const val MESSAGES = "$V1/chat/messages"
        const val CHANNELS = "$V1/chat/channels"
        const val UPLOAD = "$V1/chat/upload"
        fun channel(id: String) = "$V1/chat/channels/$id"
        fun leave(channelId: String) = "$V1/chat/channels/$channelId/leave"
        fun addMember(channelId: String) = "$V1/chat/channels/$channelId/members"
        fun removeMember(channelId: String, userId: String) = "$V1/chat/channels/$channelId/members/$userId"
        fun messages(channelId: String) = "$V1/chat/channels/$channelId/messages"
        fun message(id: String) = "$V1/chat/messages/$id"
    }

    object MasterList {
        const val BASE = "$V1/master-list"
        const val PERMISSIONS = "$V1/master-list/permissions"
        const val LIST = "$V1/master-list/list"
        const val FILTER_OPTIONS = "$V1/master-list/filter-options"
        const val QUICK_STATS = "$V1/master-list/quick-stats"
        fun details(type: String, id: String) = "$V1/master-list/details/$type/$id"
        const val EXPORT_FILTERED = "$V1/master-list/export-filtered"
        const val EXPORT = "$V1/master-list/export"
    }

    object Master {
        const val BASE = "$V1/master"
        const val BULK = "$V1/master/bulk"
        const val TYPES = "$V1/master-types"
    }

    object Dropdowns {
        const val BASE = "$V1/dropdowns"
    }

    object Notifications {
        const val BASE = "$V1/notifications"
        const val MY = "$V1/notifications/my-notifications"
        fun read(id: String) = "$V1/notifications/$id/read"
        const val READ_ALL_API = "$V1/notifications/read-all"
        const val MARK_READ = "$V1/notifications/mark-read"
        const val MARK_ALL_READ = "$V1/notifications/mark-all-read"
    }

    object Announcements {
        const val BASE = "$V1/announcements"
    }

    object Sessions {
        const val ME = "$V1/sessions/me"
        const val BASE = "$V1/sessions"
        fun session(id: String) = "$V1/sessions/$id"
        fun revoke(id: String) = "$V1/sessions/$id/revoke"
        const val REVOKE_ALL = "$V1/sessions/revoke-all"
        const val BULK_DELETE = "$V1/sessions/bulk-delete"
    }

    object Reconciliation {
        const val TOP = "$V1/reconciliation/top"
        const val DETAIL = "$V1/reconciliation/detail"
        const val SUMMARY = "$V1/reconciliation/summary"
    }

    object Purchases {
        const val BASE = "$V1/purchases"
        const val BULK_UPDATE = "$V1/purchases/bulk-update"
        const val RETURNS = "$V1/purchases/returns"
        const val ANALYTICS = "$V1/purchases/analytics"
        const val PENDING_PAYMENTS = "$V1/purchases/pending-payments"
        fun purchase(id: String) = "$V1/purchases/$id"
        fun status(id: String) = "$V1/purchases/$id/status"
        fun attachments(id: String) = "$V1/purchases/$id/attachments"
        fun attachment(purchaseId: String, fileIndex: Int) = "$V1/purchases/$purchaseId/attachments/$fileIndex"
        fun payments(id: String) = "$V1/purchases/$id/payments"
        fun payment(purchaseId: String, paymentId: String) = "$V1/purchases/$purchaseId/payments/$paymentId"
        fun cancel(id: String) = "$V1/purchases/$id/cancel"
        fun returnOrder(id: String) = "$V1/purchases/$id/return"
        fun returnById(id: String) = "$V1/purchases/returns/$id"
    }

    object PartyTransactionsV2 {
        const val BASE = "$V1/party-transactions"
        fun tx(id: String) = "${BASE}/$id"
        fun settle(id: String) = "${BASE}/$id/settle"
    }

    object Automation {
        const val BASE = "$V1/automation"
        fun item(id: String) = "${BASE}/$id"
        const val WEBHOOKS = "$V1/automation/webhooks"
        fun trigger(id: String) = "${BASE}/$id/trigger"
    }

    object Feed {
        const val BASE = "$V1/feed"
        fun post(id: String) = "${BASE}/$id"
        fun react(id: String) = "${BASE}/$id/react"
    }

    object Assets {
        const val BASE = "$V1/assets"
    }

    object StorefrontPublic {
        const val BASE = "$V1/store"
    }

    object StorefrontAdmin {
        const val BASE = "$V1/admin/storefront"
    }

    object StorefrontRules {
        const val BASE = "$V1/admin/storefront/rules"
    }

    object Hrms {
        const val BASE = "$V1/hrms"
        const val DEPARTMENTS = "$V1/hrms/departments"
        const val DESIGNATIONS = "$V1/hrms/designations"
        const val SHIFTS = "$V1/hrms/shifts"
        const val SHIFT_GROUPS = "$V1/hrms/shift-groups"
        const val LEAVE_REQUESTS = "$V1/hrms/leave-requests"
        const val LEAVE_BALANCES = "$V1/hrms/leave-balances"
        const val ATTENDANCE_LOGS = "$V1/hrms/attendance/logs"
        const val ATTENDANCE_DAILY = "$V1/hrms/attendance/daily"
        const val ATTENDANCE_MACHINES = "$V1/hrms/attendance/machines"
        const val ATTENDANCE_GEOFENCES = "$V1/hrms/attendance/geofences"
        const val ATTENDANCE_HOLIDAYS = "$V1/hrms/attendance/holidays"
    }

    /** @deprecated Use [ApexApiPaths] nested objects; kept for incremental migration. */
    object Legacy {
        object Auth {
            const val LOGIN = ApexApiPaths.Auth.LOGIN
            const val SIGNUP = ApexApiPaths.Auth.SIGNUP
            const val LOGOUT = ApexApiPaths.Auth.LOGOUT
            const val REFRESH = ApexApiPaths.Auth.REFRESH_TOKEN
        }
        object Organization {
            const val CREATE = ApexApiPaths.Organization.CREATE
            const val MY_ORGANIZATION = ApexApiPaths.Organization.MY_ORGANIZATION
        }
    }
}

/** Compatibility alias — prefer [ApexApiPaths] in new code. */
typealias ApiEndpoints = ApexApiPaths.Legacy
