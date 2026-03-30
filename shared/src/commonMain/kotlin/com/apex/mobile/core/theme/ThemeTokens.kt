package com.apex.mobile.core.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Design tokens derived from Angular `src/styles/themes.scss` (compact scale + “Neon Eclipse” accent).
 * Use these in Composables instead of ad-hoc literals so mobile stays aligned with the web theme system.
 */
object ApexSpacing {
    val xs = 4.dp
    val sm = 6.dp
    val md = 8.dp
    val lg = 12.dp
    val xl = 16.dp
    val x2l = 24.dp
    val x3l = 32.dp
    val x4l = 44.dp
    val x5l = 56.dp
}

object ApexRadii {
    val sm = 6.dp
    val md = 10.dp
    val lg = 20.dp
    val xl = 28.dp
    val pill = 999.dp
}

object ApexColorsTokens {
    val accentPrimary = Color(0xFFFF6600)
    val accentSecondary = Color(0xFFFF8533)
    val accentTertiary = Color(0xFFFFAA66)
    val accentHover = Color(0xFFE05500)
    val bgPrimaryDark = Color(0xFF01040F)
    val bgSecondaryDark = Color(0xFF080E22)
    val textOnAccent = Color.White
    val textPrimaryLight = Color(0xFF1A1A1A)
    val textSecondaryLight = Color(0xFF5C5C5C)
    val success = Color(0xFF22D3A0)
    val warning = Color(0xFFFBBF24)
    val error = Color(0xFFF87171)
    val info = Color(0xFF60A5FA)
    val surfaceLight = Color.White
    val backgroundLight = Color(0xFFF5F5F5)
    val borderLight = Color(0xFFE0E0E0)
    val focusRing = Color(0x4D3B82F6)
}

object ApexTypographyScale {
    /** Relative to Angular --font-size-* (compact). Map into Material [androidx.compose.material.Typography] in [ApexTheme]. */
    const val scaleTag = "themes.scss :root compact scale"
}
