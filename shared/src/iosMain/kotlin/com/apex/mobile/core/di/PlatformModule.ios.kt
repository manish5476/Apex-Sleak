package com.apex.mobile.core.di

import com.apex.mobile.core.config.AppEnvironment
import org.koin.dsl.module

/**
 * Defaults align with Angular [environment.prod.ts]. Override here for local device testing
 * (simulator: use machine localhost, e.g. `http://127.0.0.1:5000/api`).
 */
actual fun platformModule() = module {
    single {
        AppEnvironment(
            apiUrl = "https://apex-1ed5.onrender.com/api",
            socketUrl = "https://apex-1ed5.onrender.com",
            production = true,
        )
    }
}
