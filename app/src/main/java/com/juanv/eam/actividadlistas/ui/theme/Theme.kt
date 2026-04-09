package com.juanv.eam.actividadlistas.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AppColorScheme = lightColorScheme(
    primary            = Purple700,
    onPrimary          = White,
    primaryContainer   = Purple100,
    onPrimaryContainer = Purple900,

    secondary            = Lilac,
    onSecondary          = White,
    secondaryContainer   = Purple50,
    onSecondaryContainer = Purple900,

    tertiary            = Beige,
    onTertiary          = DarkText,
    tertiaryContainer   = Cream,
    onTertiaryContainer = DarkText,

    background         = Cream,
    onBackground       = DarkText,

    surface            = White,
    onSurface          = DarkText,
    onSurfaceVariant   = GrayText,

    error              = Color(0xFFB00020),
    onError            = White,
    errorContainer     = Color(0xFFFFDAD6),
    onErrorContainer   = Color(0xFF410002)
)

@Composable
fun ActividadListasTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography  = Typography,
        content     = content
    )
}