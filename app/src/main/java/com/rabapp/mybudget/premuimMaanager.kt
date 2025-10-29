package com.rabapp.mybudget

import android.content.Context
import android.util.Log

interface PremiumManager {
    fun isPremiumUser(): Boolean
}

// Sample Premium Manager Implementation
class SubscriptionManager(private val context: Context) : PremiumManager {

    companion object {
        private const val PREFS_NAME = "premium_prefs"
        private const val KEY_IS_PREMIUM = "is_premium"
    }

    private val sharedPrefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun isPremiumUser(): Boolean {
        return sharedPrefs.getBoolean(KEY_IS_PREMIUM, false)
    }

    fun setPremiumStatus(isPremium: Boolean) {
        sharedPrefs.edit().putBoolean(KEY_IS_PREMIUM, isPremium).apply()
        Log.d("SubscriptionManager", "Premium status set to: $isPremium")
    }
}
