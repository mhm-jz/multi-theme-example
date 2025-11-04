package com.example.multithemeexample.theme


import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
interface AppColorsFactory {
    val primary: Color
    val secondary: Color
    val background: Color
    val surface: Color
    val error: Color
    val success: Color
    val warning: Color
    val info: Color
    val fontDefault: Color
    val fontMuted: Color
    val fontEmph: Color
}
