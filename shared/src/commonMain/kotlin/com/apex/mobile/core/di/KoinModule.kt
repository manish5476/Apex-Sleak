package com.apex.mobile.core.di

import com.apex.mobile.core.api.modules.AdminAnalyticsChartApiService
import com.apex.mobile.core.api.modules.AnnouncementApiService
import com.apex.mobile.core.api.modules.AssetsApiService
import com.apex.mobile.core.api.modules.AutomationFeedPartyTxApiService
import com.apex.mobile.core.api.modules.ChatHttpApiService
import com.apex.mobile.core.api.modules.ErpMasterApiService
import com.apex.mobile.core.api.modules.FinanceTransactionApiService
import com.apex.mobile.core.api.modules.GlobalSearchApiService
import com.apex.mobile.core.api.modules.HrmsApiService
import com.apex.mobile.core.api.modules.MasterDataApiService
import com.apex.mobile.core.api.modules.MasterDropdownApiService
import com.apex.mobile.core.api.modules.MasterListApiService
import com.apex.mobile.core.api.modules.NotificationsHttpApiService
import com.apex.mobile.core.api.modules.NotesApiService
import com.apex.mobile.core.api.modules.OrganizationExtendedApiService
import com.apex.mobile.core.api.modules.PurchaseApiService
import com.apex.mobile.core.api.modules.SessionApiService
import com.apex.mobile.core.api.modules.SmartRuleApiService
import com.apex.mobile.core.api.modules.StorefrontAdminApiService
import com.apex.mobile.core.api.modules.StorefrontCartApiService
import com.apex.mobile.core.api.modules.StorefrontPublicApiService
import com.apex.mobile.core.api.modules.SystemAdminApiService
import com.apex.mobile.core.api.modules.UserManagementApiService
import com.apex.mobile.core.config.AppEnvironment
import com.apex.mobile.core.network.ApexRemoteApi
import com.apex.mobile.core.network.createAuthorizedHttpClient
import com.apex.mobile.core.session.SessionStore
import com.apex.mobile.core.socket.createApexSocketGateway
import com.apex.mobile.core.storage.TokenManager
import com.russhwolf.settings.Settings
import org.koin.core.KoinApplication
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin
import org.koin.dsl.module
import org.koin.core.module.Module

val appModule: Module = module {
    // Inject Multiplatform Settings
    single { Settings() }

    // Inject our custom TokenManager
    single { TokenManager(get()) }

    single { SessionStore(get()) }

    // Inject the fully configured Ktor Client
    single { createAuthorizedHttpClient(get(), get()) }

    single { ApexRemoteApi(get()) }

    // --------------
    // Domain HTTP surfaces (Angular module parity; inject where needed)
    // --------------
    single { ErpMasterApiService(get()) }
    single { NotesApiService(get()) }
    single { HrmsApiService(get()) }
    single { AdminAnalyticsChartApiService(get()) }
    single { PurchaseApiService(get()) }
    single { AssetsApiService(get()) }
    single { OrganizationExtendedApiService(get()) }
    single { UserManagementApiService(get()) }
    single { MasterDataApiService(get()) }
    single { MasterDropdownApiService(get()) }
    single { StorefrontPublicApiService(get()) }
    single { StorefrontCartApiService(get()) }
    single { StorefrontAdminApiService(get()) }
    single { SmartRuleApiService(get()) }
    single { ChatHttpApiService(get()) }
    single { NotificationsHttpApiService(get()) }
    single { MasterListApiService(get()) }
    single { FinanceTransactionApiService(get()) }
    single { AutomationFeedPartyTxApiService(get()) }
    single { SystemAdminApiService(get()) }
    single { AnnouncementApiService(get()) }
    single { SessionApiService(get()) }
    single { GlobalSearchApiService(get()) }

    single {
        createApexSocketGateway(
            socketUrl = { get<AppEnvironment>().socketUrl.trimEnd('/') },
            tokenProvider = { get<TokenManager>().accessToken },
            organizationIdProvider = { get<SessionStore>().organizationId },
            userIdProvider = { get<SessionStore>().userId },
            onTokenExpired = {
                get<TokenManager>().clear()
                get<SessionStore>().clear()
            },
        )
    }

    // --------------
    // Auth Module
    // --------------
    single { com.apex.mobile.features.auth.api.AuthApi(get()) }
    single {
        com.apex.mobile.features.auth.repository.AuthRepository(
            get(),
            get(),
            get(),
            get(),
        )
    }
    factory { com.apex.mobile.features.auth.AuthViewModel(get(), get()) }
    factory { com.apex.mobile.features.auth.SignupViewModel(get()) }

    // --------------
    // Organization Module
    // --------------
    single { com.apex.mobile.features.organization.api.OrganizationApi(get()) }
    single { com.apex.mobile.features.organization.repository.OrganizationRepository(get()) }
    factory { com.apex.mobile.features.organization.OrganizationViewModel(get()) }

    // --------------
    // Home/Dashboard Module
    // --------------
    factory { com.apex.mobile.features.home.HomeViewModel(get()) }

    // --------------
    // User / Employee Module
    // --------------
    single { com.apex.mobile.features.user.api.UserApi(get()) }
    single { com.apex.mobile.features.user.repository.UserRepository(get()) }
    factory { com.apex.mobile.features.user.UserListViewModel(get()) }
    factory { com.apex.mobile.features.user.UserDetailsViewModel(get()) }
}

fun initKoin(appDeclaration: KoinApplication.() -> Unit = {}) {
    if (GlobalContext.getOrNull() != null) return
    startKoin {
        appDeclaration()
        modules(appModule, platformModule())
    }
}
