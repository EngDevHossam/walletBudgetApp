package com.rabapp.mybudget

import android.content.Context
import android.content.res.Configuration
import android.os.Build
import androidx.annotation.RequiresApi
import java.util.Locale

object LocalizationUtil {
    @RequiresApi(Build.VERSION_CODES.N)
    fun getSystemLanguage(context: Context): String {
        return context.resources.configuration.locales.get(0).language
    }

    @RequiresApi(Build.VERSION_CODES.N)
    fun isArabicLocale(context: Context): Boolean {
        return getSystemLanguage(context) == "ar"
    }

    fun setLocale(context: Context, languageCode: String): Context {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)

        val resources = context.resources
        val configuration = Configuration(resources.configuration)
        configuration.setLocale(locale)

        return context.createConfigurationContext(configuration)
    }
}