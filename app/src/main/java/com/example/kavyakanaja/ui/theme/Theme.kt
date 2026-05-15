package com.example.kavyakanaja.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KavyaColorScheme = lightColorScheme(
    primary = PrimaryBrown,
    onPrimary = Color.White,
    primaryContainer = BackgroundCream,
    onPrimaryContainer = PrimaryBrownDark,
    secondary = SecondaryGold,
    onSecondary = Color.Black,
    secondaryContainer = WarmCream,
    onSecondaryContainer = PrimaryBrownDark,
    tertiary = RoyalPurple,
    onTertiary = Color.White,
    background = BackgroundCream,
    onBackground = OnSurfaceBrown,
    surface = SurfaceParchment,
    onSurface = OnSurfaceBrown,
    surfaceVariant = CardWhite,
    onSurfaceVariant = InkBrownLight
)

@Composable
fun KavyaKanajaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KavyaColorScheme,
        typography = Typography,
        content = content
    )
}