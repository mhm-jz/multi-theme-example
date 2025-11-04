package com.example.multithemeexample.theme


import androidx.compose.ui.graphics.Color

object DarkFactory : AppColorsFactory {
    override val primary = Color(0xFF83C5BE)
    override val secondary = Color(0xFF006D77)
    override val background = Color(0xFF121212)
    override val surface = Color(0xFF1E1E1E)
    override val error = Color(0xFFCF6679)
    override val success = Color(0xFF81C784)
    override val warning = Color(0xFFFFD54F)
    override val info = Color(0xFF64B5F6)
    override val fontDefault = Color(0xFFFFFFFF)
    override val fontMuted = Color(0xFFAAAAAA)
    override val fontEmph = Color(0xFFFFFFFF)
}
