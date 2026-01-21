package tech.hookin.hook_ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

object HookUIDefaults {
    val DarkGreen = Color(0xFF1B5E20)
    val MediumGreen = Color(0xFF2E7D32)
    val LightGreen = Color(0xFF4CAF50)
    val VeryLightGreen = Color(0xFF81C784)
    val GreenBackground = Color(0xFFF1F8F2)
    val GreenSurface = Color(0xFFE8F5E9)

    val colorScheme = lightColorScheme(
        primary = DarkGreen,
        onPrimary = Color.White,
        primaryContainer = GreenSurface,
        onPrimaryContainer = DarkGreen,

        secondary = MediumGreen,
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFC8E6C9),
        onSecondaryContainer = DarkGreen,

        tertiary = LightGreen,
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFB2DFDB),
        onTertiaryContainer = Color(0xFF004D40),

        error = Color(0xFFB00020),
        onError = Color.White,
        errorContainer = Color(0xFFFDECEA),
        onErrorContainer = Color(0xFF410002),

        background = GreenBackground,
        onBackground = Color(0xFF1A1C1A),

        surface = Color.White,  // Standard Card/TextField Background
        onSurface = Color(0xFF1A1C1A),
        surfaceVariant = GreenSurface,
        onSurfaceVariant = Color(0xFF424940),
        surfaceTint = LightGreen,

        inverseSurface = Color(0xFF2F312E),
        inverseOnSurface = Color(0xFFF0F1EC),
        inversePrimary = VeryLightGreen,

        outline = MediumGreen,
        outlineVariant = Color(0xFFA5D6A7),

        scrim = Color.Black,

        surfaceBright = Color(0xFFFAFDFA),      // Helle Surface
        surfaceContainer = Color(0xFFEEF1EC),   // Container Background
        surfaceContainerHigh = Color(0xFFE8EBE6),
        surfaceContainerHighest = Color(0xFFE2E5E0),
        surfaceContainerLow = Color(0xFFF4F7F2),
        surfaceContainerLowest = Color.White,
        surfaceDim = Color(0xFFDADDD9)
    )

    val darkColorScheme = darkColorScheme(
        primary = LightGreen,
        onPrimary = DarkGreen,
        primaryContainer = MediumGreen,
        onPrimaryContainer = Color(0xFFE8F5E9),

        secondary = VeryLightGreen,
        onSecondary = DarkGreen,
        secondaryContainer = Color(0xFF1B5E20),
        onSecondaryContainer = Color(0xFFC8E6C9),

        tertiary = Color(0xFF4DB6AC),
        onTertiary = Color(0xFF003D33),
        tertiaryContainer = Color(0xFF005048),
        onTertiaryContainer = Color(0xFFB2DFDB),

        error = Color(0xFFCF6679),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),

        background = Color(0xFF1A1C1A),
        onBackground = Color(0xFFE1E3E0),

        surface = Color(0xFF1F1F1F),
        onSurface = Color(0xFFE1E3E0),
        surfaceVariant = Color(0xFF424940),
        onSurfaceVariant = Color(0xFFC1C9BE),
        surfaceTint = LightGreen,

        inverseSurface = Color(0xFFE1E3E0),
        inverseOnSurface = Color(0xFF2F312E),
        inversePrimary = DarkGreen,

        outline = Color(0xFF8B9389),
        outlineVariant = Color(0xFF424940),

        scrim = Color.Black,

        surfaceBright = Color(0xFF3A3D39),
        surfaceContainer = Color(0xFF1E201E),
        surfaceContainerHigh = Color(0xFF282B28),
        surfaceContainerHighest = Color(0xFF333633),
        surfaceContainerLow = Color(0xFF1A1C1A),
        surfaceContainerLowest = Color(0xFF0F110F),
        surfaceDim = Color(0xFF111311)
    )
}
