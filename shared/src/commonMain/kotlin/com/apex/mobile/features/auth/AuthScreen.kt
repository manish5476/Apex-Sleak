package com.apex.mobile.features.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apex.mobile.core.theme.ApexRadii
import com.apex.mobile.core.theme.ApexSpacing
import com.apex.mobile.core.ui.ApexTextField
import com.apex.mobile.features.organization.CreateOrganizationScreen

class AuthScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel = getScreenModel<AuthViewModel>()
        val state by viewModel.state.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        var identifier by remember { mutableStateOf("") } // email or phone
        var password by remember { mutableStateOf("") }
        var uniqueShopId by remember { mutableStateOf("") }
        var rememberMe by remember { mutableStateOf(false) }
        var submitError by remember { mutableStateOf<String?>(null) }

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                navigator.replaceAll(com.apex.mobile.features.home.HomeScreen())
            }
        }

        Scaffold(
            backgroundColor = MaterialTheme.colors.background
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(ApexSpacing.x2l),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Modern Brand Header
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = ApexSpacing.x3l)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(RoundedCornerShape(ApexRadii.md))
                                .background(MaterialTheme.colors.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "A", 
                                style = MaterialTheme.typography.h4, 
                                color = Color.White,
                                fontWeight = FontWeight.Black
                            )
                        }
                        Spacer(Modifier.height(ApexSpacing.lg))
                        Text(
                            "Apex Infinity", 
                            style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            "Precision engineering management", 
                            style = MaterialTheme.typography.caption,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    // Login Card / Form
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(ApexRadii.lg))
                            .background(MaterialTheme.colors.surface)
                            .padding(ApexSpacing.x2l)
                    ) {
                        Text(
                            "Sign in", 
                            style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(Modifier.height(ApexSpacing.md))
                        Text(
                            "Welcome back! Please enter your details.",
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                        )

                        Spacer(Modifier.height(ApexSpacing.x2l))

                        val emailOrPhoneError = remember(identifier) {
                            if (identifier.isBlank()) null
                            else {
                                val emailRegex = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                                val phoneRegex = Regex("^\\+?[0-9]{7,15}$")
                                if (emailRegex.matches(identifier) || phoneRegex.matches(identifier)) null
                                else "Enter a valid email or phone"
                            }
                        }

                        ApexTextField(
                            label = "Email or phone",
                            value = identifier,
                            onValueChange = { identifier = it },
                            error = emailOrPhoneError,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Shop ID",
                            value = uniqueShopId,
                            onValueChange = { uniqueShopId = it.uppercase() },
                            helper = "Organization identifier",
                            error = if (uniqueShopId.isBlank() && state.error != null) "Shop ID is required" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        if (state.showSessionLimitDialog) {
                            AlertDialog(
                                onDismissRequest = { viewModel.dismissSessionLimitDialog() },
                                title = { Text("Session Limit Reached") },
                                text = { Text("You have reached the maximum number of concurrent sessions. Would you like to logout from other devices and sign in here?") },
                                confirmButton = {
                                    Button(
                                        onClick = {
                                            viewModel.login(identifier, password, uniqueShopId, forceLogout = true)
                                        }
                                    ) {
                                        Text("Yes, Logout Others")
                                    }
                                },
                                dismissButton = {
                                    TextButton(onClick = { viewModel.dismissSessionLimitDialog() }) {
                                        Text("Cancel")
                                    }
                                },
                                shape = RoundedCornerShape(ApexRadii.md),
                                backgroundColor = MaterialTheme.colors.surface,
                                contentColor = MaterialTheme.colors.onSurface
                            )
                        }

                        ApexTextField(
                            label = "Password",
                            value = password,
                            onValueChange = { password = it },
                            visualTransformation = PasswordVisualTransformation(),
                            error = if (password.isBlank() && state.error != null) "Password is required" else null,
                        )

                        Spacer(Modifier.height(ApexSpacing.md))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = rememberMe,
                                onCheckedChange = { rememberMe = it }
                            )
                            Text(
                                "Keep me signed in",
                                style = MaterialTheme.typography.caption
                            )
                        }

                        Spacer(Modifier.height(ApexSpacing.xl))

                        if (submitError != null || state.error != null) {
                            Text(
                                submitError ?: state.error ?: "", 
                                color = MaterialTheme.colors.error,
                                style = MaterialTheme.typography.caption
                            )
                            Spacer(Modifier.height(ApexSpacing.md))
                        }

                        if (state.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.CenterHorizontally),
                                color = MaterialTheme.colors.primary
                            )
                        } else {
                            Button(
                                onClick = {
                                    submitError = validateLogin(identifier, uniqueShopId, password)
                                    if (submitError == null) {
                                        viewModel.login(identifier, password, uniqueShopId.uppercase())
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                shape = RoundedCornerShape(ApexRadii.md),
                                elevation = ButtonDefaults.elevation(0.dp, 0.dp)
                            ) {
                                Text("Sign in", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(Modifier.height(ApexSpacing.x2l))

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextButton(onClick = { navigator.push(SignupScreen()) }) {
                            Text("Don't have an account? Start trial")
                        }
                        TextButton(onClick = { navigator.push(CreateOrganizationScreen()) }) {
                            Text("Setup new organization")
                        }
                    }
                }
            }
        }
    }
}

private fun validateLogin(
    identifier: String,
    uniqueShopId: String,
    password: String,
): String? {
    if (identifier.isBlank()) return "Email or phone is required."
    val emailRegex = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
    val phoneRegex = Regex("^\\+?[0-9]{7,15}$")
    if (!emailRegex.matches(identifier) && !phoneRegex.matches(identifier)) {
        return "Enter a valid email or phone."
    }
    if (uniqueShopId.isBlank()) return "Shop ID is required."
    if (password.isBlank()) return "Password is required."
    return null
}
