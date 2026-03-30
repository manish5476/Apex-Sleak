package com.apex.mobile.features.user

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Shield
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apex.mobile.core.theme.ApexRadii
import com.apex.mobile.core.theme.ApexSpacing

class UserDetailsScreen(private val userId: String) : Screen {

    @Composable
    override fun Content() {
        val viewModel = getScreenModel<UserDetailsViewModel>()
        val state by viewModel.state.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        LaunchedEffect(userId) {
            viewModel.loadUserDetails(userId)
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Employee Details", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { navigator.pop() }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    backgroundColor = MaterialTheme.colors.surface,
                    elevation = 0.dp
                )
            },
            backgroundColor = MaterialTheme.colors.background
        ) { padding ->
            if (state.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (state.error != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(state.error!!, color = MaterialTheme.colors.error)
                }
            } else {
                state.user?.let { user ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding)
                            .verticalScroll(rememberScrollState())
                            .padding(ApexSpacing.x2l),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Profile Header
                        Box(
                            modifier = Modifier
                                .size(96.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colors.primary.copy(alpha = 0.1f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                user.name.take(1).uppercase(),
                                color = MaterialTheme.colors.primary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 36.sp
                            )
                        }
                        
                        Spacer(Modifier.height(ApexSpacing.lg))
                        
                        Text(
                            user.name,
                            style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Bold)
                        )
                        
                        Text(
                            user.role?.name ?: "No Role Assigned",
                            style = MaterialTheme.typography.subtitle1,
                            color = MaterialTheme.colors.primary
                        )
                        
                        Spacer(Modifier.height(ApexSpacing.x2l))
                        
                        // Action / Info Section
                        InfoSection("Contact Information") {
                            InfoItem(Icons.Default.Email, "Email", user.email)
                            InfoItem(Icons.Default.Phone, "Phone", user.phone)
                        }
                        
                        Spacer(Modifier.height(ApexSpacing.lg))
                        
                        InfoSection("Employment Details") {
                            InfoItem(Icons.Default.Shield, "Status", user.status)
                            InfoItem(Icons.Default.Shield, "Role Type", if (user.isOwner) "Owner" else "Staff")
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun InfoSection(title: String, content: @Composable ColumnScope.() -> Unit) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(ApexRadii.lg))
                .background(MaterialTheme.colors.surface)
                .padding(ApexSpacing.lg)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.overline.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
            )
            Spacer(Modifier.height(ApexSpacing.md))
            content()
        }
    }

    @Composable
    private fun InfoItem(icon: ImageVector, label: String, value: String) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = ApexSpacing.sm),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
            )
            Spacer(Modifier.width(ApexSpacing.md))
            Column {
                Text(
                    label,
                    style = MaterialTheme.typography.caption,
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
                )
                Text(
                    value,
                    style = MaterialTheme.typography.body2.copy(fontWeight = FontWeight.Medium)
                )
            }
        }
    }
}
