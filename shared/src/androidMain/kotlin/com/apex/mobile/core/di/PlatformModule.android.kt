package com.apex.mobile.core.di

import com.apex.mobile.core.config.AppEnvironment
import com.myapplication.common.BuildConfig
import org.koin.dsl.module

actual fun platformModule() = module {
    single {
        AppEnvironment(
            apiUrl = BuildConfig.API_URL,
            socketUrl = BuildConfig.SOCKET_URL,
            production = BuildConfig.IS_PRODUCTION,
        )
    }
}
