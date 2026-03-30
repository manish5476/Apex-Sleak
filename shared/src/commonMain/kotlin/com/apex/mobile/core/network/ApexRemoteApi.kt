package com.apex.mobile.core.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

/**
 * Ktor counterpart to Angular [BaseApiService]: same-origin paths under [AppEnvironment.apiUrl].
 * Use [ApexApiPaths] for every path; call sites stay aligned with `api.ts` / `master-api.service.ts`.
 */
class ApexRemoteApi(
    @PublishedApi internal val http: HttpClient,
) {

    suspend inline fun <reified T> get(
        path: String,
        query: Map<String, String?> = emptyMap(),
    ): T = http.get(path) {
        query.forEach { (k, v) -> if (v != null) parameter(k, v) }
    }.body()

    suspend inline fun <reified T> post(path: String, body: Any? = null): T = http.post(path) {
        contentType(ContentType.Application.Json)
        if (body != null) setBody(body)
    }.body()

    suspend inline fun <reified T> patch(path: String, body: Any? = null): T = http.patch(path) {
        contentType(ContentType.Application.Json)
        if (body != null) setBody(body)
    }.body()

    suspend inline fun <reified T> put(path: String, body: Any? = null): T = http.put(path) {
        contentType(ContentType.Application.Json)
        if (body != null) setBody(body)
    }.body()

    suspend inline fun <reified T> delete(path: String, body: Any? = null): T = http.delete(path) {
        contentType(ContentType.Application.Json)
        if (body != null) setBody(body)
    }.body()
}
