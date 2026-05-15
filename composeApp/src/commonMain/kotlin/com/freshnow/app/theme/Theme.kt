package com.freshnow.app.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val FreshNowColorScheme = lightColorScheme(
    primary           = Primary,
    onPrimary         = TextOnPrimary,
    primaryContainer  = PrimaryContainer,
    onPrimaryContainer= Primary,
    secondary         = PrimaryLight,
    onSecondary       = TextOnPrimary,
    tertiary          = Accent,
    onTertiary        = TextOnPrimary,
    background        = Background,
    onBackground      = TextPrimary,
    surface           = Surface,
    onSurface         = TextPrimary,
    surfaceVariant    = SurfaceAlt,
    onSurfaceVariant  = TextSecondary,
    outline           = Border,
    error             = Error,
)

@Composable
fun FreshNowTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FreshNowColorScheme,
        typography  = FreshNowTypography,
        content     = content
    )
}
