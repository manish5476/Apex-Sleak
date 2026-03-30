package com.apex.mobile.core.socket

import io.socket.client.IO
import io.socket.client.Socket
import org.json.JSONObject

actual fun createApexSocketGateway(
    socketUrl: () -> String,
    tokenProvider: () -> String?,
    organizationIdProvider: () -> String?,
    @Suppress("UNUSED_PARAMETER") userIdProvider: () -> String?,
    onTokenExpired: () -> Unit,
): ApexSocketGateway = AndroidApexSocketGateway(
    socketUrl,
    tokenProvider,
    organizationIdProvider,
    onTokenExpired,
)

private class AndroidApexSocketGateway(
    private val socketUrl: () -> String,
    private val tokenProvider: () -> String?,
    private val organizationIdProvider: () -> String?,
    private val onTokenExpired: () -> Unit,
) : AbstractApexSocketGateway() {

    private var socket: Socket? = null

    override fun connect() {
        val token = tokenProvider() ?: return
        if (socket?.connected() == true) return

        disconnect()

        val opts = IO.Options().apply {
            transports = arrayOf("websocket", "polling")
            auth = hashMapOf("token" to token)
            reconnection = true
            reconnectionAttempts = 10
            reconnectionDelay = 1000
            reconnectionDelayMax = 5000
            timeout = 30000
        }

        val s = IO.socket(socketUrl().trimEnd('/'), opts)
        socket = s

        s.on(Socket.EVENT_CONNECT) {
            setState(ApexSocketConnectionState.Connected)
            val orgId = organizationIdProvider() ?: return@on
            s.emit(SocketEvents.JOIN_ORG, JSONObject().put("organizationId", orgId))
            s.emit(SocketEvents.SUBSCRIBE_NOTIFICATIONS)
            s.emit(SocketEvents.GET_INITIAL_DATA)
        }

        s.on(SocketEvents.THEME_CHANGED) { args ->
            val raw = args.getOrNull(0) ?: return@on
            val themeId = when (raw) {
                is JSONObject -> raw.optString("themeId")
                else -> runCatching { JSONObject(raw.toString()).optString("themeId") }.getOrNull().orEmpty()
            }
            if (themeId.isNotBlank()) tryEmitTheme(themeId)
        }

        s.on(SocketEvents.PONG) {
            setHealth(ApexSocketHealth.Healthy)
        }

        s.on(SocketEvents.NEW_ANNOUNCEMENT) { args ->
            val raw = args.getOrNull(0) ?: return@on
            tryEmitAnnouncement(raw.toString())
        }

        s.on(Socket.EVENT_CONNECT_ERROR) { args ->
            val msg = args.getOrNull(0)?.toString().orEmpty()
            if (msg.contains("TOKEN_EXPIRED")) {
                setState(ApexSocketConnectionState.Reconnecting)
                onTokenExpired()
            } else {
                setState(ApexSocketConnectionState.Disconnected)
            }
        }

        s.on(Socket.EVENT_DISCONNECT) {
            setState(ApexSocketConnectionState.Disconnected)
        }

        s.on(SocketEvents.FORCE_LOGOUT) { args ->
            tryEmitForceLogout(args.getOrNull(0)?.toString().orEmpty())
            disconnectLocal()
        }

        s.on(SocketEvents.SYSTEM_STATS) { args ->
            tryEmitStats(args.getOrNull(0)?.toString().orEmpty())
        }

        s.connect()
    }

    private fun disconnectLocal() {
        socket?.off()
        socket?.disconnect()
        socket = null
        setState(ApexSocketConnectionState.Disconnected)
    }

    override fun disconnect() {
        disconnectLocal()
    }

    override fun emit(event: String, payload: String?) {
        val s = socket ?: return
        if (!s.connected()) return
        if (payload.isNullOrBlank()) {
            s.emit(event)
        } else {
            s.emit(event, JSONObject(payload))
        }
    }

    override fun updateAuthToken(@Suppress("UNUSED_PARAMETER") token: String) {
        disconnectLocal()
        connect()
    }

    override fun ping() {
        socket?.emit(SocketEvents.PING)
    }

    private fun Array<out Any>.getOrNull(index: Int): Any? =
        if (index in indices) this[index] else null
}
