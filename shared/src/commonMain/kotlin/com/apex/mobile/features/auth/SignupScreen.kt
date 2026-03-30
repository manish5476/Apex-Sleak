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
import com.apex.mobile.features.auth.model.SignupRequest

class SignupScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel = getScreenModel<SignupViewModel>()
        val state by viewModel.state.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var phone by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var uniqueShopId by remember { mutableStateOf("") }
        var termsAccepted by remember { mutableStateOf(false) }
        var submitError by remember { mutableStateOf<String?>(null) }

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                navigator.pop()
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
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(ApexSpacing.x2l),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Brand Header
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = ApexSpacing.x2l)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(ApexRadii.md))
                                .background(MaterialTheme.colors.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "A", 
                                style = MaterialTheme.typography.h5, 
                                color = Color.White,
                                fontWeight = FontWeight.Black
                            )
                        }
                        Spacer(Modifier.height(ApexSpacing.md))
                        Text(
                            "Create account", 
                            style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            "Start your 14-day free trial today.", 
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    // Signup Card
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(ApexRadii.lg))
                            .background(MaterialTheme.colors.surface)
                            .padding(ApexSpacing.x2l)
                    ) {
                        ApexTextField(
                            label = "Full name",
                            value = name,
                            onValueChange = { name = it },
                            error = if (name.isNotBlank() && name.length < 2) "Minimum 2 characters" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Email address",
                            value = email,
                            onValueChange = { email = it },
                            error = if (email.isNotBlank() && !email.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))) "Invalid email format" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Phone number",
                            value = phone,
                            onValueChange = { phone = it },
                            error = if (phone.isNotBlank() && !phone.matches(Regex("^\\+?[0-9]{7,15}$"))) "Invalid phone format" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Shop ID",
                            value = uniqueShopId,
                            onValueChange = { uniqueShopId = it.uppercase() },
                            helper = "Letters, numbers and hyphens",
                            error = if (uniqueShopId.isNotBlank() && !uniqueShopId.matches(Regex("^[A-Z0-9-]+$"))) "Invalid format" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Password",
                            value = password,
                            onValueChange = { password = it },
                            visualTransformation = PasswordVisualTransformation(),
                            error = if (password.isNotBlank() && password.length < 8) "Min 8 characters" else null,
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))

                        ApexTextField(
                            label = "Confirm password",
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            visualTransformation = PasswordVisualTransformation(),
                            error = if (confirmPassword.isNotBlank() && confirmPassword != password) "Passwords do not match" else null,
                        )

                        Spacer(Modifier.height(ApexSpacing.lg))
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = termsAccepted,
                                onCheckedChange = { termsAccepted = it }
                            )
                            Text(
                                "I agree to the Terms & Privacy Policy",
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
                            )
                        } else {
                            Button(
                                onClick = {
                                    submitError = validateSignup(name, email, phone, uniqueShopId, password, confirmPassword, termsAccepted)
                                    if (submitError == null) {
                                        viewModel.signup(SignupRequest(name, email, phone, password, uniqueShopId.uppercase()))
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                                shape = RoundedCornerShape(ApexRadii.md),
                                elevation = ButtonDefaults.elevation(0.dp, 0.dp)
                            ) {
                                Text("Create account", fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(Modifier.height(ApexSpacing.x2l))
                    TextButton(onClick = { navigator.pop() }) {
                        Text("Already have an account? Sign in")
                    }
                }
            }
        }
    }
}

private fun validateSignup(
    name: String,
    email: String,
    phone: String,
    uniqueShopId: String,
    password: String,
    confirmPassword: String,
    termsAccepted: Boolean,
): String? {
    if (name.length < 2) return "Full name must be at least 2 characters."
    if (email.isBlank() || !email.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))) return "Enter a valid email."
    if (phone.isBlank() || !phone.matches(Regex("^\\+?[0-9]{7,15}$"))) return "Enter a valid phone number."
    if (uniqueShopId.isBlank() || !uniqueShopId.matches(Regex("^[A-Z0-9-]+$"))) return "Enter a valid Shop ID."
    if (password.length < 8) return "Password must be at least 8 characters."
    if (confirmPassword != password) return "Passwords do not match."
    if (!termsAccepted) return "You must accept the terms to continue."
    return null
}
