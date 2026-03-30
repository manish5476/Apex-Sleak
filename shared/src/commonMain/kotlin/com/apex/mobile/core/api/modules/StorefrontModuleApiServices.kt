package com.apex.mobile.core.api.modules

import kotlin.PublishedApi
import com.apex.mobile.core.network.ApexApiPaths
import com.apex.mobile.core.network.ApexRemoteApi
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

@PublishedApi
internal fun storefrontStoreRoot(orgSlug: String) = "${ApexApiPaths.StorefrontPublic.BASE}/$orgSlug"

@PublishedApi
internal fun storefrontCartRoot(orgSlug: String) = "${storefrontStoreRoot(orgSlug)}/cart"

/** [StorefrontPublicService]. */
class StorefrontPublicApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getOrganizationInfo(orgSlug: String) = api.get<T>(storefrontStoreRoot(orgSlug))
    suspend inline fun <reified T> getSitemap(orgSlug: String) = api.get<T>("${storefrontStoreRoot(orgSlug)}/sitemap")
    suspend inline fun <reified T> getStoreMetadata(orgSlug: String) = api.get<T>("${storefrontStoreRoot(orgSlug)}/meta")
    suspend inline fun <reified T> getShopFilters(orgSlug: String) = api.get<T>("${storefrontStoreRoot(orgSlug)}/filters")
    suspend inline fun <reified T> getPage(orgSlug: String, pageSlug: String = "home") =
        api.get<T>("${storefrontStoreRoot(orgSlug)}/$pageSlug")
    suspend inline fun <reified T> getProducts(orgSlug: String, params: Map<String, String?> = emptyMap()) =
        api.get<T>("${storefrontStoreRoot(orgSlug)}/products", params)
    suspend inline fun <reified T> getProductBySlug(orgSlug: String, productSlug: String) =
        api.get<T>("${storefrontStoreRoot(orgSlug)}/products/$productSlug")
    suspend inline fun <reified T> searchProducts(orgSlug: String, query: String) =
        api.get<T>("${storefrontStoreRoot(orgSlug)}/search", mapOf("q" to query))
    suspend inline fun <reified T> getCategories(orgSlug: String) = api.get<T>("${storefrontStoreRoot(orgSlug)}/categories")
    suspend inline fun <reified T> getBrands(orgSlug: String) = api.get<T>("${storefrontStoreRoot(orgSlug)}/brands")
}

/** [StorefrontCartService]. */
class StorefrontCartApiService(@PublishedApi internal val api: ApexRemoteApi) {
    suspend inline fun <reified T> getCart(orgSlug: String) = api.get<T>(storefrontCartRoot(orgSlug))
    suspend inline fun <reified T> addItem(orgSlug: String, body: Any) = api.post<T>("${storefrontCartRoot(orgSlug)}/items", body)
    suspend inline fun <reified T> updateItemQuantity(orgSlug: String, cartItemId: String, quantity: Int) =
        api.patch<T>(
            "${storefrontCartRoot(orgSlug)}/items/$cartItemId",
            buildJsonObject { put("quantity", quantity) },
        )
    suspend inline fun <reified T> removeItem(orgSlug: String, cartItemId: String) =
        api.delete<T>("${storefrontCartRoot(orgSlug)}/items/$cartItemId")
    suspend inline fun <reified T> clearCart(orgSlug: String) = api.delete<T>(storefrontCartRoot(orgSlug))
    suspend inline fun <reified T> validateCart(orgSlug: String) = api.get<T>("${storefrontCartRoot(orgSlug)}/validate")
    suspend inline fun <reified T> mergeCart(orgSlug: String, sessionToken: String) =
        api.post<T>("${storefrontCartRoot(orgSlug)}/merge", mapOf("sessionToken" to sessionToken))
}

/** [StorefrontAdminService]. */
class StorefrontAdminApiService(@PublishedApi internal val api: ApexRemoteApi) {
    @PublishedApi internal val b = ApexApiPaths.StorefrontAdmin.BASE
    suspend inline fun <reified T> getLayout() = api.get<T>("$b/layout")
    suspend inline fun <reified T> updateLayout(body: Any) = api.put<T>("$b/layout", body)
    suspend inline fun <reified T> resetLayout() = api.delete<T>("$b/layout/reset")
    suspend inline fun <reified T> getSectionTypes(includeSystem: Boolean = false) =
        api.get<T>("$b/sections", mapOf("includeSystem" to includeSystem.toString()))
    suspend inline fun <reified T> getTemplates(params: Map<String, String?> = emptyMap()) =
        api.get<T>("$b/templates", params)
    suspend inline fun <reified T> getAvailableThemes() = api.get<T>("$b/themes")
    suspend inline fun <reified T> getPages(params: Map<String, String?> = emptyMap()) = api.get<T>("$b/pages", params)
    suspend inline fun <reified T> createPage(body: Any) = api.post<T>("$b/pages", body)
    suspend inline fun <reified T> getPageById(pageId: String) = api.get<T>("$b/pages/$pageId")
    suspend inline fun <reified T> updatePage(pageId: String, body: Any) = api.put<T>("$b/pages/$pageId", body)
    suspend inline fun <reified T> deletePage(pageId: String) = api.delete<T>("$b/pages/$pageId")
    suspend inline fun <reified T> publishPage(pageId: String) = api.post<T>("$b/pages/$pageId/publish")
    suspend inline fun <reified T> unpublishPage(pageId: String) = api.post<T>("$b/pages/$pageId/unpublish")
    suspend inline fun <reified T> setHomepage(pageId: String) = api.post<T>("$b/pages/$pageId/set-homepage")
    suspend inline fun <reified T> duplicatePage(pageId: String, body: Any? = null) =
        api.post<T>("$b/pages/$pageId/duplicate", body)
    suspend inline fun <reified T> getPageAnalytics(pageId: String, period: String = "30d") =
        api.get<T>("$b/pages/$pageId/analytics", mapOf("period" to period))
}

/** [SmartRuleService]. */
class SmartRuleApiService(@PublishedApi internal val api: ApexRemoteApi) {
    @PublishedApi internal val b = ApexApiPaths.StorefrontRules.BASE
    suspend inline fun <reified T> getAllRules(params: Map<String, String?> = emptyMap()) = api.get<T>(b, params)
    suspend inline fun <reified T> getRuleById(id: String) = api.get<T>("$b/$id")
    suspend inline fun <reified T> createRule(body: Any) = api.post<T>(b, body)
    suspend inline fun <reified T> updateRule(id: String, body: Any) = api.put<T>("$b/$id", body)
    suspend inline fun <reified T> deleteRule(id: String) = api.delete<T>("$b/$id")
    suspend inline fun <reified T> previewRule(body: Any) = api.post<T>("$b/preview", body)
    suspend inline fun <reified T> executeRule(id: String, bypassCache: Boolean = false) =
        api.post<T>("$b/$id/execute", buildJsonObject { put("bypassCache", bypassCache) })
    suspend inline fun <reified T> clearCache(id: String) = api.post<T>("$b/$id/clear-cache")
}
