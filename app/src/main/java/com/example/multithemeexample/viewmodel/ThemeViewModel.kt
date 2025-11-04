package com.example.multithemeexample.viewmodel


import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.multithemeexample.data.ThemePreferencesManager
import kotlinx.coroutines.launch


class ThemeViewModel(private val prefsManager: ThemePreferencesManager) : ViewModel() {

    var userThemeChoice by mutableStateOf<Boolean?>(prefsManager.userThemeChoice)
        private set

    fun updateUserThemeChoice(isDark: Boolean?) {
        userThemeChoice = isDark
        viewModelScope.launch {
            prefsManager.userThemeChoice = isDark
        }
    }
}
