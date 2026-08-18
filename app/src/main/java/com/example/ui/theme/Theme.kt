package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val SleekColorScheme = lightColorScheme(
    primary = PrimaryBlueSleek,
    secondary = SecondaryBlueSleek,
    tertiary = TextTitleSleek,
    background = BackgroundSleek,
    surface = SurfaceWhiteSleek,
    surfaceVariant = SurfaceVariantSleek,
    onPrimary = Color.White,
    onSecondary = TextTitleSleek,
    onTertiary = TextPrimarySleek,
    onBackground = TextPrimarySleek,
    onSurface = TextPrimarySleek,
    onSurfaceVariant = TextSecondarySleek,
    outline = BorderSleek
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Sleek light theme
    dynamicColor: Boolean = false, 
    content: @Composable () -> Unit,
) {
    val colorScheme = SleekColorScheme

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
