package com.example.multithemeexample.theme



import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.multithemeexample.viewmodel.ThemeViewModel

@Composable
fun MyAppTheme(
    themeViewModel: ThemeViewModel,
    content: @Composable () -> Unit
) {
    val darkTheme = themeViewModel.userThemeChoice ?: isSystemInDarkTheme()
    val factory = if (darkTheme) DarkFactory else LightFactory

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = factory.primary,
            secondary = factory.secondary,
            background = factory.background,
            surface = factory.surface,
            error = factory.error
        )
    } else {
        lightColorScheme(
            primary = factory.primary,
            secondary = factory.secondary,
            background = factory.background,
            surface = factory.surface,
            error = factory.error
        )
    }

    CompositionLocalProvider(LocalAppColors provides factory) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography(),
            shapes = Shapes(),
            content = content
        )
    }
}
