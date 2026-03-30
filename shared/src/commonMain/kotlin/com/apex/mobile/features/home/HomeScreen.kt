package com.apex.mobile.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.apex.mobile.core.ui.MainLayout
import com.apex.mobile.core.ui.MenuItem
import com.apex.mobile.features.auth.AuthScreen
import com.apex.mobile.features.user.UserListScreen

class HomeScreen : Screen {
    
    @Composable
    override fun Content() {
        val viewModel = getScreenModel<HomeViewModel>()
        val isLoggedOut by viewModel.isLoggedOut.collectAsState()
        val navigator = LocalNavigator.currentOrThrow

        val menuItems = remember {
            listOf(
                MenuItem(
                    label = "Overview",
                    icon = Icons.Default.Home,
                    items = listOf(
                        MenuItem(
                            label = "Dashboard",
                            icon = Icons.Default.PieChart,
                            onClick = { /* Already here */ }
                        ),
                        MenuItem(
                            label = "Team Chat",
                            icon = Icons.Default.Chat,
                            onClick = { /* TODO: Chat */ }
                        )
                    )
                ),
                MenuItem(
                    label = "Human Resources",
                    icon = Icons.Default.AccountBox,
                    items = listOf(
                        MenuItem(
                            label = "Employee List",
                            icon = Icons.Default.People,
                            onClick = { navigator.push(UserListScreen()) }
                        ),
                        MenuItem(
                            label = "Attendance",
                            icon = Icons.Default.AccessTime,
                            onClick = { /* TODO: Attendance */ }
                        )
                    )
                ),
                MenuItem(
                    label = "System",
                    icon = Icons.Default.Settings,
                    items = listOf(
                        MenuItem(
                            label = "Organization",
                            icon = Icons.Default.Business,
                            onClick = { /* TODO: Org */ }
                        )
                    )
                )
            )
        }

        LaunchedEffect(isLoggedOut) {
            if (isLoggedOut) {
                navigator.replaceAll(AuthScreen())
            }
        }

        MainLayout(
            title = "Apex Infinity",
            onLogout = { viewModel.logout() },
            menuItems = menuItems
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

    @Composable
    private fun DashboardCard(modifier: Modifier = Modifier, icon: ImageVector, title: String, value: String, tint: Color) {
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
}
