package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkFarmColorScheme = darkColorScheme(
    primary = MintPrimaryDark,
    onPrimary = OnMintDark,
    primaryContainer = ForestContainerDark,
    onPrimaryContainer = MeadowInkDark,
    secondary = GoldDark,
    onSecondary = OnGoldDark,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = GoldInkDark,
    tertiary = VetTealDark,
    onTertiary = OnVetTealDark,
    tertiaryContainer = VetTealContainerDark,
    onTertiaryContainer = VetTealInkDark,
    background = NightBackground,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightSurfaceHigh,
    onSurfaceVariant = NightInkMuted,
    outline = NightOutline,
    outlineVariant = NightSurfaceHigh,
    error = Color(0xFFFF8A80),
    onError = Color(0xFF5A0000),
    errorContainer = Color(0xFF7A1C1C),
    onErrorContainer = Color(0xFFFFDAD6),
)

private val LightFarmColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = MeadowContainer,
    onPrimaryContainer = OnMeadowContainer,
    secondary = HarvestGold,
    onSecondary = Color.White,
    secondaryContainer = WheatContainer,
    onSecondaryContainer = OnWheatContainer,
    tertiary = VetTeal,
    onTertiary = Color.White,
    tertiaryContainer = VetTealContainer,
    onTertiaryContainer = OnVetTealContainer,
    background = PastureBackground,
    onBackground = PastureInk,
    surface = PastureSurface,
    onSurface = PastureInk,
    surfaceVariant = PastureSurfaceLow,
    onSurfaceVariant = PastureInkMuted,
    outline = PastureOutline,
    outlineVariant = PastureOutlineVariant,
    error = VaccineOverdueRed,
    onError = Color.White,
    errorContainer = AlertRedContainer,
    onErrorContainer = AlertRedInk,
)

val FarmShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun QrFarmTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    // Keep the signature emerald-green livestock farm theme consistent across devices.
    val colorScheme = if (darkTheme) DarkFarmColorScheme else LightFarmColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FarmTypography,
        shapes = FarmShapes,
        content = content,
    )
}
