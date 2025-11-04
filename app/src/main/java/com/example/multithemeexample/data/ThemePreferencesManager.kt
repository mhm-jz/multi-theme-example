package com.example.multithemeexample.data


import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

/**
 * Single Responsibility: فقط مدیریت ذخیره/خواندن تم کاربر
 */
class ThemePreferencesManager(context: Context) {

    companion object {
        private const val PREFS_NAME = "app_theme_prefs"
        private const val KEY_USER_THEME = "key_user_theme"
    }

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var userThemeChoice: Boolean?
        get() = if (prefs.contains(KEY_USER_THEME)) {
            prefs.getBoolean(KEY_USER_THEME, false)
        } else {
            null
        }
        set(value) {
            prefs.edit {
                if (value == null) {
                    remove(KEY_USER_THEME)
                } else {
                    putBoolean(KEY_USER_THEME, value)
                }
            }
        }
}
