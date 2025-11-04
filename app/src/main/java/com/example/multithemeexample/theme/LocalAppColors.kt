package com.example.multithemeexample.theme


import androidx.compose.runtime.staticCompositionLocalOf

val LocalAppColors = staticCompositionLocalOf<AppColorsFactory> {
    error("No AppColorsFactory provided")
}
