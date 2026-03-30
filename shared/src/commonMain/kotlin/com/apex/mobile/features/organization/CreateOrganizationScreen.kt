package com.apex.mobile.features.organization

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
                navigator.popUntilRoot()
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
                    // Header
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
                            "Setup organization", 
                            style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            "Configure your workspace and primary admin.", 
                            style = MaterialTheme.typography.body2,
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    // Form Sections
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(ApexRadii.lg))
                            .background(MaterialTheme.colors.surface)
                            .padding(ApexSpacing.x2l)
                    ) {
                        SectionHeader("Organization Profile")
                        ApexTextField(
                            label = "Organization name",
                            value = organizationName,
                            onValueChange = {
                                organizationName = it
                                if (uniqueShopId.isBlank() && it.isNotBlank()) {
                                    uniqueShopId = it.replace(Regex("[^a-zA-Z0-9]"), "").take(6).uppercase()
                                }
                            },
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(
                            label = "Shop ID",
                            value = uniqueShopId,
                            onValueChange = { uniqueShopId = it.uppercase() },
                            helper = "Letters, numbers and hyphens",
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(
                            label = "Primary email",
                            value = primaryEmail,
                            onValueChange = { primaryEmail = it },
                        )
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(
                            label = "Primary phone",
                            value = primaryPhone,
                            onValueChange = { primaryPhone = it },
                        )
                        
                        Spacer(Modifier.height(ApexSpacing.x2l))
                        Divider()
                        Spacer(Modifier.height(ApexSpacing.x2l))
                        
                        SectionHeader("Headquarters Location")
                        ApexTextField(label = "Branch name", value = mainBranchName, onValueChange = { mainBranchName = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(label = "Street", value = street, onValueChange = { street = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(label = "City", value = city, onValueChange = { city = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(label = "State", value = stateText, onValueChange = { stateText = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(label = "ZIP Code", value = zipCode, onValueChange = { zipCode = it })

                        Spacer(Modifier.height(ApexSpacing.x2l))
                        Divider()
                        Spacer(Modifier.height(ApexSpacing.x2l))

                        SectionHeader("Administrator")
                        ApexTextField(label = "Owner name", value = ownerName, onValueChange = { ownerName = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(label = "Owner email", value = ownerEmail, onValueChange = { ownerEmail = it })
                        Spacer(Modifier.height(ApexSpacing.lg))
                        ApexTextField(
                            label = "Owner password",
                            value = ownerPassword,
                            onValueChange = { ownerPassword = it },
                            visualTransformation = PasswordVisualTransformation()
                        )

                        Spacer(Modifier.height(ApexSpacing.x2l))

                        if (submitError != null || state.error != null) {
                            Text(
                                submitError ?: state.error ?: "", 
                                color = MaterialTheme.colors.error,
                                style = MaterialTheme.typography.caption
                            )
                            Spacer(Modifier.height(ApexSpacing.md))
                        }

                        if (state.isLoading) {
                            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                        } else {
                            Button(
                                onClick = {
                                    submitError = validate(organizationName, uniqueShopId, primaryEmail, primaryPhone, mainBranchName, street, city, stateText, zipCode, ownerName, ownerEmail, ownerPassword, gstNumber)
                                    if (submitError == null) {
                                        viewModel.create(CreateOrganizationRequest(organizationName, uniqueShopId.uppercase(), primaryEmail, primaryPhone, gstNumber.takeIf { it.isNotBlank() }?.uppercase(), mainBranchName, BranchAddress(street, city, stateText, zipCode), ownerName, ownerEmail, ownerPassword))
                                    }
                                },
                                modifier = Modifier.fillMaxWidth().height(50.dp),
                                shape = RoundedCornerShape(ApexRadii.md),
                                elevation = ButtonDefaults.elevation(0.dp, 0.dp)
                            ) {
                                Text("Create Organization", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    Spacer(Modifier.height(ApexSpacing.x2l))
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.subtitle1.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colors.primary,
        modifier = Modifier.padding(bottom = ApexSpacing.lg)
    )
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
