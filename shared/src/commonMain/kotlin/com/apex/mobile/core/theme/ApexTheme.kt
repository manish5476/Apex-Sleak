package com.apex.mobile.core.theme

import androidx.compose.material.MaterialTheme
import androidx.compose.material.lightColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalApexSpacing = staticCompositionLocalOf { ApexSpacing }
val LocalApexRadii = staticCompositionLocalOf { ApexRadii }
val LocalApexColorTokens = staticCompositionLocalOf { ApexColorsTokens }

/** @deprecated Prefer [ApexColorsTokens] via [LocalApexColorTokens]. */
object ApexBrand {
    val AccentPrimary = ApexColorsTokens.accentPrimary
    val AccentHover = ApexColorsTokens.accentHover
    val AccentSecondary = ApexColorsTokens.accentSecondary
    val Surface = ApexColorsTokens.surfaceLight
    val Background = ApexColorsTokens.backgroundLight
    val TextPrimary = ApexColorsTokens.textPrimaryLight
    val Success = ApexColorsTokens.success
    val Error = ApexColorsTokens.error
}

private val ApexLightColors = lightColors(
    primary = ApexColorsTokens.accentPrimary,
    primaryVariant = ApexColorsTokens.accentHover,
    secondary = ApexColorsTokens.accentSecondary,
    background = ApexColorsTokens.backgroundLight,
    surface = ApexColorsTokens.surfaceLight,
    error = ApexColorsTokens.error,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = ApexColorsTokens.textPrimaryLight,
    onSurface = ApexColorsTokens.textPrimaryLight,
    onError = Color.White,
)

@Composable
fun ApexTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colors = ApexLightColors,
        content = {
            CompositionLocalProvider(
                LocalApexSpacing provides ApexSpacing,
                LocalApexRadii provides ApexRadii,
                LocalApexColorTokens provides ApexColorsTokens
            ) {
                content()
            }
        }
    )
}
