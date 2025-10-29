package com.rabapp.mybudget

import android.content.Context
import java.util.Currency
import java.util.Locale

class SettingsRepository(private val context: Context) {
    private val preferences = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    var selectedCurrency: String
        get() = preferences.getString("currency", Currency.getInstance(Locale.getDefault()).symbol)
            ?: "$"
        set(value) {
            preferences.edit().putString("currency", value).apply()
        }
}