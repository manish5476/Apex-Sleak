package com.apex.mobile.features.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Checkbox
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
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

        Scaffold { padding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // Brand panel (left)
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(0.45f)
                        .background(MaterialTheme.colors.primary.copy(alpha = 0.06f))
                        .padding(24.dp),
                ) {
                    Column(
                        verticalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Column {
                            Text("Apex", style = MaterialTheme.typography.h4)
                            Spacer(Modifier.height(16.dp))
                            Text(
                                "Build without limits.",
                                style = MaterialTheme.typography.h5
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Create your account and workspace in under a minute.",
                                style = MaterialTheme.typography.body2
                            )
                        }
                        Column {
                            Text("Included", style = MaterialTheme.typography.caption)
                            Spacer(Modifier.height(8.dp))
                            Text("• 14‑day free trial", style = MaterialTheme.typography.caption)
                            Text("• Unlimited team members", style = MaterialTheme.typography.caption)
                        }
                    }
                }

                // Form panel (right)
                Column(
                    modifier = Modifier
                        .weight(0.55f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Create account", style = MaterialTheme.typography.h5)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Set up your workspace details.",
                        style = MaterialTheme.typography.body2
                    )

                    Spacer(Modifier.height(24.dp))

                    AuthTextField(
                        label = "Full name",
                        value = name,
                        onValueChange = { name = it },
                        error = if (name.length < 2) "Minimum 2 characters" else null,
                    )
                    Spacer(Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                label = "Email",
                                value = email,
                                onValueChange = { email = it },
                                error = when {
                                    email.isBlank() -> "Required"
                                    !email.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) ->
                                        "Invalid email"
                                    else -> null
                                },
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                label = "Phone",
                                value = phone,
                                onValueChange = { phone = it },
                                error = when {
                                    phone.isBlank() -> "Required"
                                    !phone.matches(Regex("^\\+?[0-9]{7,15}$")) ->
                                        "Invalid number"
                                    else -> null
                                },
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))

                    AuthTextField(
                        label = "Shop ID",
                        value = uniqueShopId,
                        onValueChange = {
                            uniqueShopId = it.uppercase()
                        },
                        helper = "Unique workspace identifier (letters, numbers, hyphens)",
                        error = when {
                            uniqueShopId.isBlank() -> "Required"
                            !uniqueShopId.matches(Regex("^[A-Z0-9-]+$")) ->
                                "Only A–Z, 0–9 and hyphens"
                            else -> null
                        },
                    )
                    Spacer(Modifier.height(12.dp))

                    val passwordStrength = remember(password) {
                        var score = 0
                        if (password.length >= 8) score++
                        if (password.any { it.isUpperCase() }) score++
                        if (password.any { it.isDigit() }) score++
                        if (password.any { !it.isLetterOrDigit() }) score++
                        score
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                label = "Password",
                                value = password,
                                onValueChange = { password = it },
                                visualTransformation = PasswordVisualTransformation(),
                                error = if (password.length < 8) "Minimum 8 characters" else null,
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            AuthTextField(
                                label = "Confirm",
                                value = confirmPassword,
                                onValueChange = { confirmPassword = it },
                                visualTransformation = PasswordVisualTransformation(),
                                error = when {
                                    confirmPassword.isBlank() -> "Required"
                                    confirmPassword != password -> "Passwords do not match"
                                    else -> null
                                },
                            )
                        }
                    }
                    if (password.isNotBlank()) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = listOf("", "Weak", "Fair", "Good", "Strong")[passwordStrength],
                            style = MaterialTheme.typography.caption
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = termsAccepted,
                            onCheckedChange = { termsAccepted = it }
                        )
                        Spacer(Modifier.height(0.dp)) // no-op spacer to avoid width import
                        Text(
                            "I agree to the Terms of Service and Privacy Policy",
                            style = MaterialTheme.typography.caption
                        )
                    }

                    Spacer(Modifier.height(16.dp))
                    Divider()
                    Spacer(Modifier.height(16.dp))

                    submitError?.let {
                        Text(it, color = MaterialTheme.colors.error)
                        Spacer(Modifier.height(8.dp))
                    }
                    state.error?.let {
                        Text(it, color = MaterialTheme.colors.error)
                        Spacer(Modifier.height(8.dp))
                    }

                    if (state.isLoading) {
                        CircularProgressIndicator()
                    } else {
                        Button(
                            onClick = {
                                submitError = validateSignup(
                                    name,
                                    email,
                                    phone,
                                    uniqueShopId,
                                    password,
                                    confirmPassword,
                                    termsAccepted,
                                )
                                if (submitError == null) {
                                    val req = SignupRequest(
                                        name = name,
                                        email = email,
                                        phone = phone,
                                        password = password,
                                        uniqueShopId = uniqueShopId.uppercase(),
                                    )
                                    viewModel.signup(req)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text("Create account")
                        }
                        Spacer(Modifier.height(12.dp))
                        TextButton(onClick = { navigator.pop() }) {
                            Text("Already have an account? Sign in.")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AuthTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String? = null,
    helper: String? = null,
    visualTransformation: PasswordVisualTransformation? = null,
) {
    Column {
        Text(text = label, style = MaterialTheme.typography.caption)
        Spacer(Modifier.height(4.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            isError = error != null,
            visualTransformation = visualTransformation ?: androidx.compose.ui.text.input.VisualTransformation.None,
            singleLine = true,
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = MaterialTheme.colors.surface
            ),
        )
        if (helper != null && error == null) {
            Spacer(Modifier.height(2.dp))
            Text(helper, style = MaterialTheme.typography.caption)
        }
        if (error != null) {
            Spacer(Modifier.height(2.dp))
            Text(error, style = MaterialTheme.typography.caption, color = MaterialTheme.colors.error)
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
