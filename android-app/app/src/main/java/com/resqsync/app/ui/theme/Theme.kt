package com.resqsync.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = ResQSyncPrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = ResQSyncBlueContainer,
    onPrimaryContainer = ResQSyncPrimaryBlue,
    secondary = ResQSyncSuccessGreen,
    onSecondary = Color.White,
    secondaryContainer = ResQSyncSuccessContainer,
    onSecondaryContainer = ResQSyncSuccessGreen,
    tertiary = ResQSyncWarningOrange,
    onTertiary = Color.White,
    tertiaryContainer = ResQSyncWarningContainer,
    onTertiaryContainer = ResQSyncWarningOrange,
    background = ResQSyncLightBg,
    onBackground = ResQSyncTextDark,
    surface = ResQSyncLightSurface,
    onSurface = ResQSyncTextDark,
    surfaceVariant = Color(0xFFF1F5F9),
    onSurfaceVariant = ResQSyncTextMuted,
    error = ResQSyncEmergencyRed,
    onError = Color.White,
    errorContainer = ResQSyncRedContainer,
    onErrorContainer = ResQSyncEmergencyRed,
    outline = ResQSyncLightBorder,
    outlineVariant = Color(0xFFE2E8F0)
)

@Composable
fun ResQSyncTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
