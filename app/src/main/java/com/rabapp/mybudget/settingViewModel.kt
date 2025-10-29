package com.rabapp.mybudget

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    private val _currentCurrency = MutableStateFlow(getCurrencyFromPreferences())
    val currentCurrency = _currentCurrency.asStateFlow()

    private val sharedPreferences = application.getSharedPreferences("settings", Context.MODE_PRIVATE)

    private fun getCurrencyFromPreferences(): String {
        return sharedPreferences.getString("selected_currency", "$") ?: "$"
    }

    fun setCurrency(currency: String) {
        _currentCurrency.value = currency
        // Save to SharedPreferences
        sharedPreferences.edit().putString("selected_currency", currency).apply()
    }
}