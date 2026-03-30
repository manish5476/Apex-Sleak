import androidx.compose.foundation.layout.padding
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.apex.mobile.core.di.initKoin
import com.apex.mobile.core.socket.ApexSocketGateway
import com.apex.mobile.core.storage.TokenManager
import com.apex.mobile.core.theme.ApexTheme
import com.apex.mobile.features.auth.AuthScreen
import com.apex.mobile.features.home.HomeScreen
import org.koin.compose.KoinContext
import org.koin.compose.koinInject

val LocalSnackbarHostState = staticCompositionLocalOf<SnackbarHostState> {
    error("No SnackbarHostState provided")
}

@Composable
fun App() {
    // Initialize Koin only once for the Compose lifecycle
    remember { initKoin() }

    KoinContext {
        val tokenManager = koinInject<TokenManager>()
        val socketGateway = koinInject<ApexSocketGateway>()

        LaunchedEffect(Unit) {
            if (tokenManager.accessToken != null) {
                socketGateway.connect()
            }
        }

        // Splash Logics: Evaluated instantaneously on boot!
        val startScreen = if (tokenManager.accessToken != null) HomeScreen() else AuthScreen()
        val snackbarHostState = remember { SnackbarHostState() }

        CompositionLocalProvider(LocalSnackbarHostState provides snackbarHostState) {
            ApexTheme {
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    Navigator(startScreen) { navigator ->
                        SlideTransition(navigator, modifier = Modifier.padding(padding))
                    }
                }
            }
        }
    }
}

expect fun getPlatformName(): String