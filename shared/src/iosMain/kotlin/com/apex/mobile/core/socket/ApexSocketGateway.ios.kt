package com.apex.mobile.core.socket

actual fun createApexSocketGateway(
    socketUrl: () -> String,
    tokenProvider: () -> String?,
    organizationIdProvider: () -> String?,
    userIdProvider: () -> String?,
    onTokenExpired: () -> Unit,
): ApexSocketGateway = IosApexSocketGatewayStub(socketUrl, tokenProvider, organizationIdProvider, userIdProvider, onTokenExpired)

/** Placeholder until Socket.IO-Client-Swift or KMP bridge is integrated. */
private class IosApexSocketGatewayStub(
    @Suppress("UNUSED_PARAMETER") socketUrl: () -> String,
    @Suppress("UNUSED_PARAMETER") tokenProvider: () -> String?,
    @Suppress("UNUSED_PARAMETER") organizationIdProvider: () -> String?,
    @Suppress("UNUSED_PARAMETER") userIdProvider: () -> String?,
    @Suppress("UNUSED_PARAMETER") onTokenExpired: () -> Unit,
) : AbstractApexSocketGateway() {
    override fun connect() = Unit
    override fun disconnect() = Unit
    override fun emit(event: String, payload: String?) = Unit
    override fun updateAuthToken(token: String) = Unit
    override fun ping() = Unit
}
