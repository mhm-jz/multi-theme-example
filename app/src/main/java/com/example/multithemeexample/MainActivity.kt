package com.example.multithemeexample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.multithemeexample.data.ThemePreferencesManager
import com.example.multithemeexample.theme.MyAppTheme
import com.example.multithemeexample.ui.screens.ExampleScreen
import com.example.multithemeexample.viewmodel.ThemeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefsManager = ThemePreferencesManager(this)

        setContent {
            val themeViewModel: ThemeViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return ThemeViewModel(prefsManager) as T
                    }
                }
            )

            MyAppTheme(themeViewModel = themeViewModel) {
                ExampleScreen(themeViewModel = themeViewModel)
            }
        }
    }
}
