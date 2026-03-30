package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi

/** Mirrors [AdminAnalyticsService] (`admin-analytics.service.ts`). */
class AdminAnalyticsChartApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getDashboardOverview(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.DASHBOARD, params)
    suspend inline fun <reified T> getBranchComparison(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.BRANCH_COMPARISON, params)
    suspend inline fun <reified T> getFinancialDashboard(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.FINANCIALS, params)
    suspend inline fun <reified T> getCashFlowAnalysis(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CASH_FLOW, params)
    suspend inline fun <reified T> getCustomerIntelligence(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CUSTOMER_INTELLIGENCE, params)
    suspend inline fun <reified T> getCustomerSegmentation() = api.get<T>(ApexApiPaths.Analytics.CUSTOMER_SEGMENTATION)
    suspend inline fun <reified T> getCustomerLifetimeValue(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CUSTOMER_LTV, params)
    suspend inline fun <reified T> getProductPerformance(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.PRODUCT_PERFORMANCE, params)
    suspend inline fun <reified T> getDeadStockReport(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.DEAD_STOCK, params)
    suspend inline fun <reified T> getCategoryAnalytics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CATEGORY_PERFORMANCE, params)
    suspend inline fun <reified T> getOperationalMetrics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.OPERATIONAL_METRICS, params)
    suspend inline fun <reified T> getStaffPerformance(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.STAFF_PERFORMANCE, params)
    suspend inline fun <reified T> getPeakBusinessHours(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.PEAK_HOURS, params)
    suspend inline fun <reified T> getTimeBasedAnalytics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.TIME_ANALYTICS, params)
    suspend inline fun <reified T> getSalesForecast(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.FORECAST, params)
    suspend inline fun <reified T> getPredictiveAnalytics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.PREDICTIVE, params)
    suspend inline fun <reified T> getEMIAnalytics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.EMI, params)
    suspend inline fun <reified T> getRealTimeMonitoring(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.ALERTS_REALTIME, params)
    suspend inline fun <reified T> getCriticalAlerts(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CRITICAL_ALERTS, params)
    suspend inline fun <reified T> getSecurityAuditLog(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.SECURITY_AUDIT, params)
    suspend inline fun <reified T> getComplianceDashboard(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.COMPLIANCE, params)
    suspend inline fun <reified T> getDataHealth() = api.get<T>(ApexApiPaths.Analytics.HEALTH_DATA)
    suspend inline fun <reified T> getQuickMetrics(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.DASHBOARD, params)
    suspend inline fun <reified T> getInventoryHealth(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.INVENTORY_HEALTH, params)
    suspend inline fun <reified T> getChurnRiskAnalysis(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CHURN_RISK, params)
    suspend inline fun <reified T> getMarketBasketAnalysis(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.MARKET_BASKET, params)
    suspend inline fun <reified T> getPaymentBehaviorStats(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.PAYMENT_BEHAVIOR, params)
    suspend inline fun <reified T> getCustomerInsights(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Analytics.CUSTOMER_INSIGHTS, params)

    suspend inline fun <reified T> getFinancialTrend(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Chart.FINANCIAL_TREND, params)
    suspend inline fun <reified T> getSalesDistribution(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Chart.SALES_DISTRIBUTION, params)
    suspend inline fun <reified T> getBranchPerformanceRadar(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Chart.BRANCH_RADAR, params)
    suspend inline fun <reified T> getOrderFunnel(params: Map<String, String?> = emptyMap()) =
        api.get<T>(ApexApiPaths.Chart.ORDER_FUNNEL, params)
}
