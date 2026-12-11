package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

private val OfficialLightColorScheme = lightColorScheme(
    primary = NavyPrimary,
    onPrimary = Color.White,
    secondary = HeaderBlue,
    onSecondary = Color.White,
    tertiary = GoldDivider,
    background = PageBackground,
    onBackground = LabelTextDark,
    surface = PageBackground,
    onSurface = LabelTextDark,
    surfaceVariant = LabelCellBg,
    onSurfaceVariant = LabelTextDark,
    outline = TableBorderColor,
)

@Composable
fun WaterReviewTheme(
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = OfficialLightColorScheme,
            typography = AppTypography,
            content = content,
        )
    }
}
