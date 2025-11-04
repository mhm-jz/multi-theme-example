package com.example.multithemeexample.theme


import androidx.compose.ui.graphics.Color

object LightFactory : AppColorsFactory {
    override val primary = Color(0xFF006D77)
    override val secondary = Color(0xFF83C5BE)
    override val background = Color(0xFFFFFFFF)
    override val surface = Color(0xFFFFFFFF)
    override val error = Color(0xFFB00020)
    override val success = Color(0xFF4CAF50)
    override val warning = Color(0xFFFFC107)
    override val info = Color(0xFF2196F3)
    override val fontDefault = Color(0xFF000000)
    override val fontMuted = Color(0xFF666666)
    override val fontEmph = Color(0xFF111111)
}
