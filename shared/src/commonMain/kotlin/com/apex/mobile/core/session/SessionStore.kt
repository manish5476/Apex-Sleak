package com.apex.mobile.core.session

import com.russhwolf.settings.Settings
import com.russhwolf.settings.get
import com.russhwolf.settings.set

/**
 * Persists identifiers needed for Socket.IO `joinOrg` and headers, mirroring Angular auth/session storage.
 */
class SessionStore(private val settings: Settings) {
    companion object {
        private const val KEY_USER_ID = "session_user_id"
        private const val KEY_ORG_ID = "session_org_id"
        private const val KEY_ORG_NAME = "session_org_name"
        private const val KEY_UNIQUE_SHOP_ID = "session_unique_shop_id"
    }

    var userId: String?
        get() = settings[KEY_USER_ID]
        set(value) {
            if (value != null) settings[KEY_USER_ID] = value else settings.remove(KEY_USER_ID)
        }

    var organizationId: String?
        get() = settings[KEY_ORG_ID]
        set(value) {
            if (value != null) settings[KEY_ORG_ID] = value else settings.remove(KEY_ORG_ID)
        }

    var organizationName: String?
        get() = settings[KEY_ORG_NAME]
        set(value) {
            if (value != null) settings[KEY_ORG_NAME] = value else settings.remove(KEY_ORG_NAME)
        }

    var uniqueShopId: String?
        get() = settings[KEY_UNIQUE_SHOP_ID]
        set(value) {
            if (value != null) settings[KEY_UNIQUE_SHOP_ID] = value else settings.remove(KEY_UNIQUE_SHOP_ID)
        }

    fun clear() {
        listOf(KEY_USER_ID, KEY_ORG_ID, KEY_ORG_NAME, KEY_UNIQUE_SHOP_ID).forEach { settings.remove(it) }
    }
}
