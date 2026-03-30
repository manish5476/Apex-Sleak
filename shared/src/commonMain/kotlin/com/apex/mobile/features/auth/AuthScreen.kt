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

        Scaffold { padding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // Brand panel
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
                                "Built for teams who move fast.",
                                style = MaterialTheme.typography.h5
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Precision tooling for engineering teams from planning to production.",
                                style = MaterialTheme.typography.body2
                            )
                        }
                        Column {
                            Text("Stats", style = MaterialTheme.typography.caption)
                            Spacer(Modifier.height(8.dp))
                            Text("10k+ engineers • 99.9% uptime", style = MaterialTheme.typography.caption)
                        }
                    }
                }

                // Form panel
                Column(
                    modifier = Modifier
                        .weight(0.55f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Sign in", style = MaterialTheme.typography.h5)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Enter your credentials to continue.",
                        style = MaterialTheme.typography.body2
                    )

                    Spacer(Modifier.height(24.dp))

                    val emailOrPhoneError = remember(identifier) {
                        if (identifier.isBlank()) "Email or phone is required"
                        else {
                            val emailRegex = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                            val phoneRegex = Regex("^\\+?[0-9]{7,15}$")
                            if (emailRegex.matches(identifier) || phoneRegex.matches(identifier)) null
                            else "Enter a valid email or phone"
                        }
                    }

                    AuthTextField(
                        label = "Email or phone",
                        value = identifier,
                        onValueChange = { identifier = it },
                        error = emailOrPhoneError,
                    )
                    Spacer(Modifier.height(12.dp))

                    AuthTextField(
                        label = "Shop ID",
                        value = uniqueShopId,
                        onValueChange = { uniqueShopId = it.uppercase() },
                        helper = "Your workspace / organization identifier",
                        error = if (uniqueShopId.isBlank()) "Shop ID is required" else null,
                    )
                    Spacer(Modifier.height(12.dp))

                    AuthTextField(
                        label = "Password",
                        value = password,
                        onValueChange = { password = it },
                        visualTransformation = PasswordVisualTransformation(),
                        error = if (password.isBlank()) "Password is required" else null,
                    )

                    Spacer(Modifier.height(12.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = rememberMe,
                            onCheckedChange = { rememberMe = it }
                        )
                        Spacer(Modifier.height(0.dp)) // no-op spacer to avoid width import
                        Text(
                            "Keep me signed in",
                            style = MaterialTheme.typography.caption
                        )
                    }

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
                                submitError = validateLogin(identifier, uniqueShopId, password)
                                if (submitError == null) {
                                    // Backend accepts email or phone in the same field
                                    viewModel.login(identifier, password, uniqueShopId.uppercase())
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text("Sign in")
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(onClick = { navigator.push(SignupScreen()) }) {
                                Text("Start your free trial")
                            }
                            TextButton(onClick = { navigator.push(CreateOrganizationScreen()) }) {
                                Text("Setup organization")
                            }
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
