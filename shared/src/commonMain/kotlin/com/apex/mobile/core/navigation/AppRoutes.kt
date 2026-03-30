package com.apex.mobile.core.navigation

/**
 * Route identifiers aligned with Angular [src/app/app.routes.ts] and [src/app/modules/auth/auth.routes.ts].
 * Voyager uses [cafe.adriel.voyager.core.screen.Screen] types rather than string paths; these constants
 * document parity and can be used for logging, analytics, or deep links later.
 */
object AppRoutes {
    const val LANDING = ""
    const val AUTH_ROOT = "auth"
    const val AUTH_LOGIN = "auth/login"
    const val AUTH_SIGNUP = "auth/signup"
    const val AUTH_FORGOT_PASSWORD = "auth/forgot-password"
    const val AUTH_UPDATE_PASSWORD = "auth/update-password"
    const val AUTH_ORG = "auth/org"
    const val RESET_PASSWORD = "auth/resetpassword"

    const val DASHBOARD = "dashboard"
    const val ADMIN_ORGANIZATION = "admin/organization"

    /** Public storefront pattern: store/:orgSlug — mobile may consume as a deep link prefix. */
    const val STOREFRONT_PUBLIC_PREFIX = "store"
}
