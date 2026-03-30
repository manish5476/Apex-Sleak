package com.apex.mobile.core.socket

/** Socket.IO event names aligned with [SocketConnectionService] (`socket-connection.service.ts`). */
object SocketEvents {
    const val CONNECT = "connect"
    const val DISCONNECT = "disconnect"
    const val CONNECT_ERROR = "connect_error"
    const val JOIN_ORG = "joinOrg"
    const val SUBSCRIBE_NOTIFICATIONS = "subscribeNotifications"
    const val GET_INITIAL_DATA = "getInitialData"
    const val THEME_CHANGED = "themeChanged"
    const val PING = "ping"
    const val PONG = "pong"
    const val NEW_ANNOUNCEMENT = "newAnnouncement"
    const val FORCE_LOGOUT = "forceLogout"
    const val SYSTEM_STATS = "systemStats"
    const val UPDATE_THEME = "updateTheme"
}

enum class ApexSocketConnectionState {
    Disconnected,
    Connected,
    Reconnecting,
}

enum class ApexSocketHealth {
    Healthy,
    Degraded,
    Poor,
}
