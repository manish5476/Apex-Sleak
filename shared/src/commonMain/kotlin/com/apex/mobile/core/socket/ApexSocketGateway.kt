package com.apex.mobile.core.socket

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Abstraction over Angular [SocketConnectionService] (`socket-connection.service.ts`) — Socket.IO v4 server.
 * Platform [expect] factory provides a real client on Android and a no-op on iOS until native wiring exists.
 */
interface ApexSocketGateway {
    val connectionState: StateFlow<ApexSocketConnectionState>
    val connectionHealth: StateFlow<ApexSocketHealth>
    val themeChanged: SharedFlow<String>
    val forceLogout: SharedFlow<String>
    val announcementJson: SharedFlow<String>
    val systemStatsJson: SharedFlow<String>

    fun connect()
    fun disconnect()
    fun emit(event: String, payload: String? = null)
    fun updateAuthToken(token: String)
    fun ping()
}

expect fun createApexSocketGateway(
    socketUrl: () -> String,
    tokenProvider: () -> String?,
    organizationIdProvider: () -> String?,
    userIdProvider: () -> String?,
    onTokenExpired: () -> Unit,
): ApexSocketGateway

/** Shared no-op / in-memory base for stubs and testing. */
abstract class AbstractApexSocketGateway : ApexSocketGateway {
    private val _connectionState = MutableStateFlow(ApexSocketConnectionState.Disconnected)
    override val connectionState = _connectionState.asStateFlow()

    private val _health = MutableStateFlow(ApexSocketHealth.Healthy)
    override val connectionHealth = _health.asStateFlow()

    private val _theme = MutableSharedFlow<String>(extraBufferCapacity = 16)
    override val themeChanged = _theme.asSharedFlow()

    private val _force = MutableSharedFlow<String>(extraBufferCapacity = 8)
    override val forceLogout = _force.asSharedFlow()

    private val _announce = MutableSharedFlow<String>(extraBufferCapacity = 16)
    override val announcementJson = _announce.asSharedFlow()

    private val _stats = MutableSharedFlow<String>(extraBufferCapacity = 16)
    override val systemStatsJson = _stats.asSharedFlow()

    protected fun setState(s: ApexSocketConnectionState) {
        _connectionState.value = s
    }

    protected fun setHealth(h: ApexSocketHealth) {
        _health.value = h
    }

    protected fun tryEmitTheme(themeId: String) {
        _theme.tryEmit(themeId)
    }

    protected fun tryEmitForceLogout(reason: String) {
        _force.tryEmit(reason)
    }

    protected fun tryEmitAnnouncement(json: String) {
        _announce.tryEmit(json)
    }

    protected fun tryEmitStats(json: String) {
        _stats.tryEmit(json)
    }
}
