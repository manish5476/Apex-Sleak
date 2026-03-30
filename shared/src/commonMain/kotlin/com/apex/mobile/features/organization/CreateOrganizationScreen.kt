package com.apex.mobile.features.organization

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
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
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
import com.apex.mobile.features.organization.model.BranchAddress
import com.apex.mobile.features.organization.model.CreateOrganizationRequest

class CreateOrganizationScreen : Screen {

    @Composable
    override fun Content() {
        val viewModel = getScreenModel<OrganizationViewModel>()
        val state by viewModel.state.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        var organizationName by remember { mutableStateOf("") }
        var uniqueShopId by remember { mutableStateOf("") }
        var primaryEmail by remember { mutableStateOf("") }
        var primaryPhone by remember { mutableStateOf("") }
        var gstNumber by remember { mutableStateOf("") }
        var mainBranchName by remember { mutableStateOf("Head Office") }
        var street by remember { mutableStateOf("") }
        var city by remember { mutableStateOf("") }
        var stateText by remember { mutableStateOf("") }
        var zipCode by remember { mutableStateOf("") }
        var ownerName by remember { mutableStateOf("") }
        var ownerEmail by remember { mutableStateOf("") }
        var ownerPassword by remember { mutableStateOf("") }

        var submitError by remember { mutableStateOf<String?>(null) }

        LaunchedEffect(state.isSuccess) {
            if (state.isSuccess) {
                // After org creation, Angular logs user in and routes to dashboard;
                // here we can send them back to auth flow or home.
                navigator.popUntilRoot()
            }
        }

        Scaffold { padding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // Brand / left panel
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
                                "Your org, your rules.",
                                style = MaterialTheme.typography.h5
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Set up your organization's workspace, configure your headquarters, and establish super-admin access in one flow.",
                                style = MaterialTheme.typography.body2
                            )
                        }
                        Column {
                            Text("Steps", style = MaterialTheme.typography.caption)
                            Spacer(Modifier.height(8.dp))
                            StepChip("Organization", active = true)
                            StepChip("Location", active = true)
                            StepChip("Admin", active = true)
                        }
                    }
                }

                // Form / right panel
                Column(
                    modifier = Modifier
                        .weight(0.55f)
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Setup organization", style = MaterialTheme.typography.h5)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Register your enterprise profile, headquarters, and primary admin.",
                        style = MaterialTheme.typography.body2
                    )

                    Spacer(Modifier.height(24.dp))
                    Text("Organization profile", style = MaterialTheme.typography.subtitle1)
                    Spacer(Modifier.height(12.dp))

                    ApexTextField(
                        label = "Organization name",
                        value = organizationName,
                        onValueChange = {
                            organizationName = it
                            // Auto-generate shop id like Angular when empty
                            if (uniqueShopId.isBlank() && it.isNotBlank()) {
                                uniqueShopId = it.replace(Regex("[^a-zA-Z0-9]"), "")
                                    .take(6)
                                    .uppercase()
                            }
                        },
                        error = if (organizationName.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "Shop ID",
                        value = uniqueShopId,
                        onValueChange = { uniqueShopId = it.uppercase() },
                        helper = "Letters, numbers and hyphens only",
                        error = when {
                            uniqueShopId.isBlank() -> "Required"
                            !uniqueShopId.matches(Regex("^[A-Z0-9-]{3,}$")) ->
                                "Only A–Z, 0–9 and hyphen, min 3 chars"
                            else -> null
                        },
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "Primary email",
                        value = primaryEmail,
                        onValueChange = { primaryEmail = it },
                        error = when {
                            primaryEmail.isBlank() -> "Required"
                            !primaryEmail.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) ->
                                "Invalid email"
                            else -> null
                        },
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "Primary phone",
                        value = primaryPhone,
                        onValueChange = { primaryPhone = it },
                        error = when {
                            primaryPhone.isBlank() -> "Required"
                            !primaryPhone.matches(Regex("^[0-9+\\-\\s]+$")) ->
                                "Invalid phone number"
                            else -> null
                        },
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "GST number (optional)",
                        value = gstNumber,
                        onValueChange = { gstNumber = it.uppercase() },
                        error = if (gstNumber.isNotBlank() &&
                            !gstNumber.matches(Regex("^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$", RegexOption.IGNORE_CASE))
                        ) {
                            "Invalid GST format"
                        } else null,
                    )

                    Spacer(Modifier.height(24.dp))
                    Divider()
                    Spacer(Modifier.height(16.dp))

                    Text("Headquarters location", style = MaterialTheme.typography.subtitle1)
                    Spacer(Modifier.height(12.dp))

                    ApexTextField(
                        label = "Branch name",
                        value = mainBranchName,
                        onValueChange = { mainBranchName = it },
                        error = if (mainBranchName.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "Street",
                        value = street,
                        onValueChange = { street = it },
                        error = if (street.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "City",
                        value = city,
                        onValueChange = { city = it },
                        error = if (city.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "State",
                        value = stateText,
                        onValueChange = { stateText = it },
                        error = if (stateText.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "ZIP / Postal code",
                        value = zipCode,
                        onValueChange = { zipCode = it },
                        error = if (zipCode.isBlank()) "Required" else null,
                    )

                    Spacer(Modifier.height(24.dp))
                    Divider()
                    Spacer(Modifier.height(16.dp))

                    Text("Administrator", style = MaterialTheme.typography.subtitle1)
                    Spacer(Modifier.height(12.dp))

                    ApexTextField(
                        label = "Owner name",
                        value = ownerName,
                        onValueChange = { ownerName = it },
                        error = if (ownerName.isBlank()) "Required" else null,
                    )
                    Spacer(Modifier.height(8.dp))

                    ApexTextField(
                        label = "Owner email",
                        value = ownerEmail,
                        onValueChange = { ownerEmail = it },
                        error = when {
                            ownerEmail.isBlank() -> "Required"
                            !ownerEmail.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) ->
                                "Invalid email"
                            else -> null
                        },
                    )
                    Spacer(Modifier.height(8.dp))

                    val passwordStrength = remember(ownerPassword) {
                        var score = 0
                        if (ownerPassword.length >= 8) score++
                        if (ownerPassword.any { it.isUpperCase() }) score++
                        if (ownerPassword.any { it.isDigit() }) score++
                        if (ownerPassword.any { !it.isLetterOrDigit() }) score++
                        score
                    }
                    ApexTextField(
                        label = "Owner password",
                        value = ownerPassword,
                        onValueChange = { ownerPassword = it },
                        visualTransformation = PasswordVisualTransformation(),
                        error = if (ownerPassword.length < 8) "Minimum 8 characters" else null,
                    )
                    if (ownerPassword.isNotBlank()) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = listOf("", "Weak", "Fair", "Good", "Strong")[passwordStrength],
                            style = MaterialTheme.typography.caption
                        )
                    }

                    Spacer(Modifier.height(24.dp))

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
                                submitError = validate(
                                    organizationName,
                                    uniqueShopId,
                                    primaryEmail,
                                    primaryPhone,
                                    mainBranchName,
                                    street,
                                    city,
                                    stateText,
                                    zipCode,
                                    ownerName,
                                    ownerEmail,
                                    ownerPassword,
                                    gstNumber,
                                )
                                if (submitError == null) {
                                    val request = CreateOrganizationRequest(
                                        organizationName = organizationName,
                                        uniqueShopId = uniqueShopId.uppercase(),
                                        primaryEmail = primaryEmail,
                                        primaryPhone = primaryPhone,
                                        gstNumber = gstNumber.takeIf { it.isNotBlank() }?.uppercase(),
                                        mainBranchName = mainBranchName,
                                        mainBranchAddress = BranchAddress(
                                            street = street,
                                            city = city,
                                            state = stateText,
                                            zipCode = zipCode,
                                        ),
                                        ownerName = ownerName,
                                        ownerEmail = ownerEmail,
                                        ownerPassword = ownerPassword,
                                    )
                                    viewModel.create(request)
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text("Create organization")
                        }
                    }

                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun ApexTextField(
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
            visualTransformation = visualTransformation ?: PasswordVisualTransformation('*').takeIf { false }
                ?: PasswordVisualTransformation().takeIf { false } ?: PasswordVisualTransformation().let { vt ->
                if (visualTransformation != null) visualTransformation else androidx.compose.ui.text.input.VisualTransformation.None
            },
            colors = TextFieldDefaults.textFieldColors(
                backgroundColor = MaterialTheme.colors.surface
            ),
            singleLine = true,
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

@Composable
private fun StepChip(label: String, active: Boolean) {
    val color = if (active) MaterialTheme.colors.primary else MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
    Text(
        text = label,
        color = color,
        style = MaterialTheme.typography.caption,
        modifier = Modifier.padding(vertical = 2.dp)
    )
}

private fun validate(
    organizationName: String,
    uniqueShopId: String,
    primaryEmail: String,
    primaryPhone: String,
    mainBranchName: String,
    street: String,
    city: String,
    stateText: String,
    zipCode: String,
    ownerName: String,
    ownerEmail: String,
    ownerPassword: String,
    gstNumber: String,
): String? {
    if (organizationName.length < 3) return "Organization name must be at least 3 characters."
    if (!uniqueShopId.matches(Regex("^[A-Z0-9-]{3,}$"))) return "Invalid Shop ID."
    if (!primaryEmail.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))) return "Invalid primary email."
    if (!primaryPhone.matches(Regex("^[0-9+\\-\\s]+$"))) return "Invalid primary phone."
    if (gstNumber.isNotBlank() &&
        !gstNumber.matches(Regex("^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$", RegexOption.IGNORE_CASE))
    ) {
        return "Invalid GST number."
    }
    if (mainBranchName.isBlank() || street.isBlank() || city.isBlank() || stateText.isBlank() || zipCode.isBlank()) {
        return "Please complete headquarters address."
    }
    if (ownerName.isBlank()) return "Owner name is required."
    if (!ownerEmail.matches(Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$"))) return "Invalid owner email."
    if (ownerPassword.length < 8) return "Owner password must be at least 8 characters."
    return null
}
