package com.apex.mobile.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.getScreenModel
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.apex.mobile.features.auth.AuthScreen

class HomeScreen : Screen {
    
    @Composable
    override fun Content() {
        val viewModel = getScreenModel<HomeViewModel>()
        val isLoggedOut by viewModel.isLoggedOut.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        LaunchedEffect(isLoggedOut) {
            if (isLoggedOut) {
                // If the user logs out, we wipe the stack and return strictly to Login
                navigator.replaceAll(AuthScreen())
            }
        }

        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("APEX Dashboard", fontWeight = FontWeight.Bold) },
                    backgroundColor = MaterialTheme.colors.surface,
                    elevation = 4.dp,
                    actions = {
                        IconButton(onClick = { viewModel.logout() }) {
                            Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
                        }
                    }
                )
            },
            backgroundColor = MaterialTheme.colors.background
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {
                Text(
                    "Overview", 
                    style = MaterialTheme.typography.h5.copy(fontWeight = FontWeight.Black),
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                // Generic Analytic Cards Mockup
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    DashboardCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.Person,
                        title = "Users",
                        value = "1,241",
                        tint = Color(0xFF4CAF50)
                    )
                    DashboardCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Default.List,
                        title = "Notes",
                        value = "342",
                        tint = Color(0xFF2196F3)
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                DashboardCard(
                    modifier = Modifier.fillMaxWidth(),
                    icon = Icons.Default.Star,
                    title = "Recent Activity",
                    value = "You logged in flawlessly via the Native KMP architecture.",
                    tint = Color(0xFFFFC107)
                )
            }
        }
    }
}

@Composable
fun DashboardCard(modifier: Modifier = Modifier, icon: ImageVector, title: String, value: String, tint: Color) {
    Card(
        modifier = modifier,
        elevation = 2.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(tint.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = tint)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(title, style = MaterialTheme.typography.subtitle2, color = Color.Gray)
            Text(value, style = MaterialTheme.typography.h6, fontWeight = FontWeight.Bold)
        }
    }
}
