package tm.edu.unidoc.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B6E5C),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8F3EF),
    onPrimaryContainer = Color(0xFF0C1A15),
    secondary = Color(0xFF1F6F5C),
    onSecondary = Color.White,
    background = Color(0xFFF3F5F2),
    onBackground = Color(0xFF1B2A24),
    surface = Color.White,
    onSurface = Color(0xFF1B2A24),
    error = Color(0xFFB3261E)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF4CC3A4),
    onPrimary = Color(0xFF0C1A15),
    primaryContainer = Color(0xFF1D3029),
    onPrimaryContainer = Color(0xFFE6EFEA),
    secondary = Color(0xFF4CC3A4),
    onSecondary = Color(0xFF0C1A15),
    background = Color(0xFF121A17),
    onBackground = Color(0xFFE6EFEA),
    surface = Color(0xFF1A2420),
    onSurface = Color(0xFFE6EFEA),
    error = Color(0xFFFF8A80)
)

@Composable
fun UniDocTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
