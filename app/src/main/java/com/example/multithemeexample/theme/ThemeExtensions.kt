package com.example.multithemeexample.theme


import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.material3.MaterialTheme

val MaterialTheme.appColors: AppColorsFactory
    @Composable
    @ReadOnlyComposable
    get() = LocalAppColors.current

