package com.apex.mobile.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apex.mobile.core.theme.ApexRadii
import com.apex.mobile.core.theme.ApexSpacing
import kotlinx.coroutines.launch

@Composable
fun MainLayout(
    title: String,
    onLogout: () -> Unit,
    menuItems: List<MenuItem>,
    content: @Composable (PaddingValues) -> Unit
) {
    val scaffoldState = rememberScaffoldState()
    val scope = rememberCoroutineScope()

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        title, 
                        style = MaterialTheme.typography.h6.copy(fontWeight = FontWeight.Bold)
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = {
                        scope.launch { scaffoldState.drawerState.open() }
                    }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                backgroundColor = MaterialTheme.colors.surface,
                elevation = 0.dp,
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout", tint = MaterialTheme.colors.error)
                    }
                }
            )
        },
        drawerContent = {
            DrawerContent(
                menuItems = menuItems,
                onItemClick = { item ->
                    item.onClick?.invoke()
                    scope.launch { scaffoldState.drawerState.close() }
                }
            )
        },
        drawerShape = RoundedCornerShape(topEnd = ApexRadii.lg, bottomEnd = ApexRadii.lg),
        backgroundColor = MaterialTheme.colors.background,
        content = content
    )
}

@Composable
private fun DrawerContent(
    menuItems: List<MenuItem>,
    onItemClick: (MenuItem) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Drawer Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colors.primary)
                .padding(ApexSpacing.x2l)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "A", 
                        color = Color.White, 
                        fontSize = 24.sp, 
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(ApexSpacing.md))
                Text(
                    "Apex Infinity", 
                    color = Color.White, 
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    "Management Portal", 
                    color = Color.White.copy(alpha = 0.7f),
                    style = MaterialTheme.typography.caption
                )
            }
        }

        Divider(color = MaterialTheme.colors.onSurface.copy(alpha = 0.05f))

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = ApexSpacing.md)
        ) {
            items(menuItems) { item ->
                DrawerItem(item, onItemClick)
            }
        }
        
        // Footer / Version
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(ApexSpacing.lg),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                "Version 1.0.0-native",
                style = MaterialTheme.typography.caption,
                color = MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
            )
        }
    }
}

@Composable
private fun DrawerItem(
    item: MenuItem,
    onItemClick: (MenuItem) -> Unit,
    level: Int = 0
) {
    var expanded by remember { mutableStateOf(false) }
    val hasChildren = item.items.isNotEmpty()

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    if (hasChildren) {
                        expanded = !expanded
                    } else {
                        onItemClick(item)
                    }
                }
                .padding(
                    horizontal = ApexSpacing.lg, 
                    vertical = ApexSpacing.md
                )
                .padding(start = (level * 16).dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (item.icon != null) {
                Icon(
                    item.icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = if (hasChildren) MaterialTheme.colors.primary else MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                )
                Spacer(Modifier.width(ApexSpacing.lg))
            } else if (level > 0) {
                // Bullet for nested items without icons
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colors.onSurface.copy(alpha = 0.3f))
                )
                Spacer(Modifier.width(ApexSpacing.x2l))
            }

            Text(
                text = item.label,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.body2.copy(
                    fontWeight = if (hasChildren && level == 0) FontWeight.Bold else FontWeight.Normal,
                    color = if (hasChildren && level == 0) MaterialTheme.colors.primary else MaterialTheme.colors.onSurface
                )
            )

            if (hasChildren) {
                Icon(
                    if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
                )
            }
        }

        if (hasChildren && expanded) {
            item.items.forEach { subItem ->
                DrawerItem(subItem, onItemClick, level + 1)
            }
        }
    }
}

