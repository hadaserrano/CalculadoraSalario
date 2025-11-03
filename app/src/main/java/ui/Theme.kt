package com.unirfp.calculadorasalario.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

// Esquemas de colores para Light y Dark Theme
private val LightColors = lightColorScheme(
    primary = HintPink,
    secondary = ButtonPink,
    background = BackgroundWhite,
    surface = BackgroundWhite,
    onPrimary = ButtonTextWhite,
    onSecondary = ButtonTextWhite,
    onBackground = TextBlack,
    onSurface = TextBlack
)

private val DarkColors = darkColorScheme(
    primary = HintPink,
    secondary = ButtonPink,
    background = BackgroundBlack,
    surface = BackgroundBlack,
    onPrimary = ButtonTextWhite,
    onSecondary = ButtonTextWhite,
    onBackground = ButtonTextWhite,
    onSurface = ButtonTextWhite
)

@Composable
fun CalculadoraSalarioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Detecta el tema del sistema por defecto
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(),
        content = content
    )
}
