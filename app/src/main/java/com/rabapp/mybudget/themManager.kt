package com.rabapp.mybudget

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate


object ThemeManager {
    private const val PREFS_NAME = "AppThemePrefs"
    private const val KEY_DARK_MODE = "isDarkModeEnabled"

    fun isDarkThemeEnabled(context: Context): Boolean {
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
    }

    fun setDarkThemeEnabled(context: Context, enabled: Boolean) {
        // Save theme preference
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_DARK_MODE, enabled)
            .apply()

        // Apply theme immediately
        AppCompatDelegate.setDefaultNightMode(
            if (enabled) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

    }}