package com.apex.mobile.core.storage

import com.russhwolf.settings.Settings
import com.russhwolf.settings.get
import com.russhwolf.settings.set

class TokenManager(private val settings: Settings) {
    companion object {
        private const val KEY_ACCESS_TOKEN = "access_token"
        private const val KEY_REFRESH_TOKEN = "refresh_token"
    }

    var accessToken: String?
        get() = settings[KEY_ACCESS_TOKEN]
        set(value) {
            if (value != null) {
                settings[KEY_ACCESS_TOKEN] = value
            } else {
                settings.remove(KEY_ACCESS_TOKEN)
            }
        }

    var refreshToken: String?
        get() = settings[KEY_REFRESH_TOKEN]
        set(value) {
            if (value != null) {
                settings[KEY_REFRESH_TOKEN] = value
            } else {
                settings.remove(KEY_REFRESH_TOKEN)
            }
        }

    fun clear() {
        settings.remove(KEY_ACCESS_TOKEN)
        settings.remove(KEY_REFRESH_TOKEN)
    }
}
