package com.rabapp.mybudget

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import com.google.android.gms.location.LocationRequest

import android.os.Looper
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.suspendCancellableCoroutine


import java.util.Currency
import java.util.Locale
import kotlin.coroutines.resume







object CurrencyManager {
    private const val PREFS_NAME = "app_settings"
    private const val CURRENCY_KEY = "selected_currency"
    private const val IS_FIRST_LAUNCH = "is_first_launch"
    private const val LOCATION_CURRENCY_SET = "location_currency_set"

    // Keep your existing CURRENCY_SYMBOLS map
    private val CURRENCY_SYMBOLS = mapOf(
        "USD" to "$",
        "EUR" to "€",
        "GBP" to "£",
        "SAR" to "ر.س",
        "AED" to "د.إ",
        "JPY" to "¥",
        "CNY" to "¥",
        "KWD" to "د.ك",
        "BHD" to "د.ب",
        "QAR" to "ر.ق",
        "OMR" to "ر.ع",
        "EGP" to "ج.م",
        "JOD" to "د.أ",
        "TRY" to "₺",
        "MAD" to "د.م",
        "DZD" to "د.ج",
        "TND" to "د.ت",
        "LBP" to "ل.ل",
        "IQD" to "د.ع",
        "CAD" to "C$"
    )



    fun detectUserLocationAndSetCurrency(context: Context, onCurrencyDetected: ((String) -> Unit)? = null) {
        // Check location permission
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            Log.d("CurrencyManager", "Location permission not granted")
            return
        }

        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    val geocoder = Geocoder(context, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(it.latitude, it.longitude, 1)

                    if (!addresses.isNullOrEmpty()) {
                        val countryCode = addresses[0].countryCode
                        val currencyCode = try {
                            // Explicitly handle some common countries
                            when (countryCode) {
                                "EG" -> "EGP"
                                "SA" -> "SAR"
                                "AE" -> "AED"
                                // Add more country-specific mappings as needed
                                else -> Currency.getInstance(Locale("", countryCode)).currencyCode
                            }
                        } catch (e: Exception) {
                            "USD" // Fallback to USD if currency detection fails
                        }

                        // Store the detected currency
                        storeCurrency(context, currencyCode)

                        // Mark that currency was set by location
                        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                        prefs.edit().putBoolean(LOCATION_CURRENCY_SET, true).apply()

                        // Callback to notify currency detection
                        onCurrencyDetected?.invoke(currencyCode)

                        Log.d("CurrencyManager", "Detected currency: $currencyCode for country: $countryCode")
                    }
                }
            }.addOnFailureListener { exception ->
                Log.e("CurrencyManager", "Location detection failed", exception)
            }
        } catch (e: SecurityException) {
            Log.e("CurrencyManager", "Location permission denied", e)
        }
    }


    fun getDefaultCurrency(context: Context): String {
        return try {
            val locale = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                // Android 7.0+ (API 24+) - use getLocales()
                context.resources.configuration.locales[0]
            } else {
                // Older Android versions - use the deprecated but working locale property
                @Suppress("DEPRECATION")
                context.resources.configuration.locale
            }

            // Explicit mapping for some common locales
            when (locale.country) {
                "US" -> "USD"
                "CA" -> "CAD"
                "AU" -> "AUD"
                "NZ" -> "NZD"
                "SG" -> "SGD"
                "HK" -> "HKD"
                "EG" -> "EGP"
                "SA" -> "SAR"
                "AE" -> "AED"
                "GB" -> "GBP"
                "JP" -> "JPY"
                "CN" -> "CNY"
                "TR" -> "TRY"
                else -> Currency.getInstance(locale).currencyCode
            }
        } catch (e: Exception) {
            Log.e("CurrencyManager", "Error getting default currency", e)
            "USD" // Fallback to USD if currency detection fails
        }
    }

    fun getCurrencySymbol(context: Context): String {
        val currencyCode = getStoredCurrency(context)

        // First, check if the stored currency code has a predefined symbol
        CURRENCY_SYMBOLS[currencyCode]?.let { return it }

        // If no predefined symbol, try to get locale info
        val locale = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                context.resources.configuration.locales[0]
            } else {
                @Suppress("DEPRECATION")
                context.resources.configuration.locale
            }
        } catch (e: Exception) {
            Locale.getDefault()
        }

        // Rest of your existing logic...
        return when (locale.country) {
            "US" -> "$"
            "CA" -> "C$"
            // ... rest of your mappings
            else -> {
                CURRENCY_SYMBOLS[currencyCode] ?: currencyCode
            }
        }
    }

    fun getStoredCurrency(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val isFirstLaunch = prefs.getBoolean(IS_FIRST_LAUNCH, true)

        if (isFirstLaunch) {
            val defaultCurrency = getDefaultCurrency(context)
            prefs.edit()
                .putString(CURRENCY_KEY, defaultCurrency)
                .putBoolean(IS_FIRST_LAUNCH, false)
                .apply()
            return defaultCurrency
        }

        return prefs.getString(CURRENCY_KEY, "USD") ?: "USD"
    }

    fun storeCurrency(context: Context, currency: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(CURRENCY_KEY, currency).apply()
    }

    // Existing method remains the same
    fun getCurrencyNamesAndSymbols(context: Context): Pair<Array<String>, Array<String>> {
        val currencies = arrayOf(
            "USD", "EUR", "GBP", "SAR", "AED",
            "JPY", "CNY", "KWD", "BHD", "QAR",
            "OMR", "EGP", "JOD", "TRY", "MAD",
            "DZD", "TND", "LBP", "IQD", "CAD"
        )

        val names = arrayOf(
            context.getString(R.string.currency_us_dollar),
            context.getString(R.string.currency_euro),
            context.getString(R.string.currency_british_pound),
            context.getString(R.string.currency_saudi_riyal),
            context.getString(R.string.currency_uae_dirham),
            context.getString(R.string.currency_japanese_yen),
            context.getString(R.string.currency_chinese_yuan),
            context.getString(R.string.currency_kuwaiti_dinar),
            context.getString(R.string.currency_bahraini_dinar),
            context.getString(R.string.currency_qatari_riyal),
            context.getString(R.string.currency_omani_riyal),
            context.getString(R.string.currency_egyptian_pound),
            context.getString(R.string.currency_jordanian_dinar),
            context.getString(R.string.currency_turkish_lira),
            context.getString(R.string.currency_moroccan_dirham),
            context.getString(R.string.currency_algerian_dinar),
            context.getString(R.string.currency_tunisian_dinar),
            context.getString(R.string.currency_lebanese_pound),
            context.getString(R.string.currency_iraqi_dinar),
            context.getString(R.string.currency_canadian_dollar)
        )

        return Pair(currencies, names)
    }

    // New method to check if currency was set by location
    fun wasCurrencySetByLocation(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(LOCATION_CURRENCY_SET, false)
    }
}

@Composable
fun rememberCurrency(): String {
    val context = LocalContext.current
    return remember {
        // This will now return the locale's currency on first launch
        CurrencyManager.getStoredCurrency(context)
    }
}