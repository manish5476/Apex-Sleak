package com.apex.mobile.core.ui

import androidx.compose.ui.graphics.vector.ImageVector

data class MenuItem(
    val label: String,
    val icon: ImageVector? = null,
    val onClick: (() -> Unit)? = null,
    val items: List<MenuItem> = emptyList(),
    val isExpanded: Boolean = false
)
