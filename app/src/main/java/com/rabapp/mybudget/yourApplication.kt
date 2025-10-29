package com.rabapp.mybudget

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.gms.ads.MobileAds
import com.rabapp.mybudget.SettingActivity.Companion.KEY_THEME
import com.rabapp.mybudget.SettingActivity.Companion.THEME_DARK
import com.rabapp.mybudget.SettingActivity.Companion.THEME_LIGHT
import java.util.Locale

class YourApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }


   // private lateinit var appOpenAdManager: AppOpenAdManager
    private lateinit var subscriptionManager: SubscriptionManager

    override fun onCreate() {
        super.onCreate()
       // applySavedTheme()

        // Initialize TransactionManager
        TransactionnManager(this)
        MobileAds.initialize(this) {
            // Initialization complete
        }
      //  AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        // Apply saved theme
       /* val isDarkMode = getSharedPreferences(SettingActivity.PREFS_NAME, Context.MODE_PRIVATE)
            .getString(SettingActivity.KEY_THEME, SettingActivity.THEME_LIGHT) == SettingActivity.THEME_DARK

        AppCompatDelegate.setDefaultNightMode(
            if (isDarkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )*/
        // Retrieve saved theme and apply it on app startup
        val prefs = getSharedPreferences("CurrencyPrefs", Context.MODE_PRIVATE)
        val savedTheme = prefs.getString(KEY_THEME, THEME_LIGHT)
        subscriptionManager = SubscriptionManager(this)
        //appOpenAdManager = AppOpenAdManager(this, subscriptionManager)

        val nightMode = when (savedTheme) {
            THEME_DARK -> AppCompatDelegate.MODE_NIGHT_YES
            THEME_LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            else -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        }

        AppCompatDelegate.setDefaultNightMode(nightMode)

        applySavedTheme()

    }
    private fun applySavedTheme() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isDarkTheme = prefs.getBoolean(KEY_THEME, false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkTheme) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
       // setupLanguage()
    }
    fun getSubscriptionManager(): SubscriptionManager {
        return subscriptionManager
    }

    private fun getStoredLanguage(): String {
        return getSharedPreferences(SettingActivity.PREFS_NAME, Context.MODE_PRIVATE)
            .getString(SettingActivity.KEY_LANGUAGE, SettingActivity.DEFAULT_LANGUAGE) ?: "en"
    }

    private fun setupLanguage() {
        val savedLanguage = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LANGUAGE, DEFAULT_LANGUAGE)

        val locale = when (savedLanguage) {
            "ar" -> Locale("ar")
            "en" -> Locale("en")
            else -> Locale("ar") // Default to Arabic
        }
        Locale.setDefault(locale)

        val config = Configuration(resources.configuration)
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }

    companion object {
        const val PREFS_NAME = "AppSettings"
        const val KEY_LANGUAGE = "selected_language"
        const val KEY_THEME = "is_dark_theme"
        const val DEFAULT_LANGUAGE = "en"
    }




    override fun attachBaseContext(base: Context) {
        // Retrieve the saved language, default to Arabic if not set
        val languageCode = base.getSharedPreferences(SettingActivity.PREFS_NAME, Context.MODE_PRIVATE)
            .getString(SettingActivity.KEY_LANGUAGE, "ar") ?: "ar"

        super.attachBaseContext(updateLocale(base, languageCode))
    }

    /*private fun updateLocale(locale: Locale) {
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }*/

    private fun updateLocale(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val configuration = context.resources.configuration
        configuration.setLocale(locale)

        return context.createConfigurationContext(configuration)
    }
}