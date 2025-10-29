package com.rabapp.mybudget

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.play.core.review.ReviewManagerFactory
import androidx.compose.material3.AlertDialog

import java.util.Locale
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.rabapp.mybudget.ui.theme.MyBudgetTheme


/*
class SettingActivity : ComponentActivity() {

    companion object {
        const val PREFS_NAME = "CurrencyPrefs"
        const val KEY_CURRENCY = "selected_currency"
        const val DEFAULT_CURRENCY = "USD"
        const val KEY_LANGUAGE = "selected_language"
        const val DEFAULT_LANGUAGE = "en"
        const val KEY_THEME = "app_theme"
        const val THEME_LIGHT = "light"
        const val THEME_DARK = "dark"
        private const val SUPPORT_EMAIL = "support@3rabapp.com"

        val CURRENCIES = arrayOf(
            "USD", "EUR", "GBP", "SAR", "AED",
            "JPY", "CNY", "KWD", "BHD", "QAR",
            "OMR", "EGP", "JOD", "TRY", "MAD",
            "DZD", "TND", "LBP", "IQD", "CAD"
        )

        val CURRENCY_NAMES = arrayOf(
            "دولار أمريكي", "يورو", "جنيه إسترليني", "ريال سعودي", "درهم إماراتي",
            "ين ياباني", "يوان صيني", "دينار كويتي", "دينار بحريني", "ريال قطري",
            "ريال عماني", "جنيه مصري", "دينار أردني", "ليرة تركية", "درهم مغربي",
            "دينار جزائري", "دينار تونسي", "ليرة لبنانية", "دينار عراقي", "دولار كندي"
        )
    }

    // Apps data structure
    data class App(
        val name: String,
        val drawableResource: String,
        val packageName: String,
        val description: String
    )

    private val appsList = listOf(
        App(
            name = "Budget",
            drawableResource = "budget",
            packageName = "com.rabapp.mybudget",
            description = "Your Ultimate Budget Tracker"
        ),
        App(
            name = "SendSnap",
            drawableResource = "sendsnap",
            packageName = "com.threearabapp.Sendsnap",
            description = "Send snap for snapchat pranks"
        ),
        App(
            name = "Period Tracker",
            drawableResource = "dawra",
            packageName = "com.arabapp.period_tracker_app",
            description = "Track your period"
        ),
        App(
            name = "CleanGuru",
            drawableResource = "cleanguru",
            packageName = "com.arabapps.cleangru",
            description = "Clean and organize your phone"
        ),
        App(
            name = "Kitaba",
            drawableResource = "kitaba",
            packageName = "com.kitaba",
            description = "Writing and text editor app"
        ),
        App(
            name = "Fitcal",
            drawableResource = "fitcal",
            packageName = "com.arabpp.fitcal",
            description = "Health and lose weight, gain muscle"
        ),
        App(
            name = "Muslim - Qibla",
            drawableResource = "muslim",
            packageName = "com.arabapps.qibla2",
            description = "تعرض لك اتجاه القبلة بدقة"
        ),
        App(
            name = "Speed Test",
            drawableResource = "speed",
            packageName = "com.rabapp.networkspeed.android",
            description = "Your Ultimate Internet Speed Companion"
        ),
        App(
            name = "Zakhrafa",
            drawableResource = "zakhrpha",
            packageName = "com.rabapp.zakhrapha",
            description = "Arabic text decoration and styling"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyBudgetTheme {
                SettingsScreen(
                    onBackPressed = { finish() },
                    onLanguageSelected = { languageCode ->
                        saveLanguage(languageCode)
                        updateLocale(languageCode)
                        restartApp()
                    },
                    onRateApp = {
                        // Choose one of these approaches:
                        showRateApp() // For Google In-App Review
                        // OR
                        // showCustomRatingDialog() // For custom dialog
                    },
                    onShareFeedback = { sendFeedbackEmail() },
                    onHavingIssues = { sendIssuesEmail() },
                    onNotEnjoying = { sendNotEnjoyingEmail() },
                    onShareApp = { shareApp() },
                    onOpenApp = { packageName -> openPlayStoreApp(packageName) },
                    apps = appsList
                )
            }
        }
    }

    private fun saveLanguage(languageCode: String) {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANGUAGE, languageCode)
            .apply()
    }

    private fun updateLocale(languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        createConfigurationContext(config)
        resources.updateConfiguration(config, resources.displayMetrics)
    }

    private fun restartApp() {
        val intent = packageManager.getLaunchIntentForPackage(packageName)?.apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        startActivity(intent)
        finish()
    }

    private fun showRateApp() {
        val reviewManager = ReviewManagerFactory.create(this)
        val request = reviewManager.requestReviewFlow()

        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val reviewInfo = task.result
                reviewManager.launchReviewFlow(this, reviewInfo)
                    .addOnCompleteListener {
                        openPlayStoreListing()
                    }
            } else {
                openPlayStoreListing()
            }
        }
    }

    private fun openPlayStoreListing() {
        try {
            startActivity(Intent(Intent.ACTION_VIEW,
                Uri.parse("market://details?id=com.rabapp.mybudget")))
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=com.rabapp.mybudget")))
        }
    }

    private fun sendFeedbackEmail() {
        val subject = "Feedback: App Suggestion"
        val body = "Hello,\n\nI would like to suggest..."
        sendEmail(subject, body)
    }

    private fun sendIssuesEmail() {
        val subject = "Having Issues"
        val body = "Hello,\n\nI'm experiencing issues with the app:\n\n" +
                "Issue description:\n" +
                "- \n\n" +
                "Device information:\n" +
                "- Android version: ${android.os.Build.VERSION.RELEASE}\n" +
                "- Device model: ${android.os.Build.MODEL}\n" +
                "- App version: [Please specify]\n\n" +
                "Please help me resolve this issue.\n\n" +
                "Thank you!"
        sendEmail(subject, body)
    }

    private fun sendNotEnjoyingEmail() {
        val subject = "Not Enjoying the App"
        val body = "Hello,\n\nI'm not enjoying the app experience and would like to provide feedback:\n\n" +
                "What I don't like:\n" +
                "- \n\n" +
                "Suggestions for improvement:\n" +
                "- \n\n" +
                "What would make me enjoy the app more:\n" +
                "- \n\n" +
                "Thank you for listening to user feedback!"
        sendEmail(subject, body)
    }

    private fun sendEmail(subject: String, body: String) {
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$SUPPORT_EMAIL")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }

        try {
            startActivity(Intent.createChooser(emailIntent, "Send email..."))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No email client found.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun shareApp() {
        val appUrl = "https://play.google.com/store/apps/details?id=$packageName"
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Check out this app")
            putExtra(Intent.EXTRA_TEXT, "Download this amazing app from the Play Store: $appUrl")
        }

        try {
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No app available to share", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openPlayStoreApp(packageName: String) {
        Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
            startActivity(this)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onBackPressed: () -> Unit,
    onLanguageSelected: (String) -> Unit,
    onRateApp: () -> Unit,
    onShareFeedback: () -> Unit,
    onHavingIssues: () -> Unit,
    onNotEnjoying: () -> Unit,
    onShareApp: () -> Unit,
    onOpenApp: (String) -> Unit,
    apps: List<SettingActivity.App>
) {
    var showLanguageDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = onBackPressed) {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowRight,
                                contentDescription = "Back",
                                tint = Color.Black
                            )
                        }
                        Text(
                            text = "Main Settings",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Language Settings Section
            item {
                SettingsSection(title = "Language Settings") {
                    SettingsItem(
                        icon = Icons.Default.Settings,
                        iconColor = Color(0xFF007AFF),
                        title = "Arabic",
                        onClick = { showLanguageDialog = true }
                    )
                }
            }

            // Help us improve section
            item {
                SettingsSection(title = "Help us to improve our app") {
                    Column {
                        SettingsItem(
                            icon = Icons.Default.Star,
                            iconColor = Color(0xFFFFD700),
                            title = "Rate Our App",
                            onClick = onRateApp
                        )

                        SettingsItem(
                            icon = Icons.Default.Email,
                            iconColor = Color(0xFF34C759),
                            title = "Share Your Feedback",
                            onClick = onShareFeedback
                        )

                        SettingsItem(
                            icon = Icons.Default.Warning,
                            iconColor = Color(0xFFFF9500),
                            title = "Having Issues?",
                            onClick = onHavingIssues
                        )

                        SettingsItem(
                            icon = Icons.Default.Close,
                            iconColor = Color(0xFFFF3B30),
                            title = "Not Enjoying the App?",
                            onClick = onNotEnjoying
                        )

                        SettingsItem(
                            icon = Icons.Default.Share,
                            iconColor = Color(0xFF007AFF),
                            title = "Share App with Friends",
                            onClick = onShareApp,
                            showDivider = false
                        )
                    }
                }
            }

            // Check out our apps section
            item {
                SettingsSection(title = "Check out our apps") {
                    Column {
                        apps.forEachIndexed { index, app ->
                            AppPromotionItem(
                                app = app,
                                onClick = { onOpenApp(app.packageName) },
                                showDivider = index < apps.size - 1
                            )
                        }
                    }
                }
            }
        }
    }

    // Language Selection Dialog
    if (showLanguageDialog) {
        LanguageSelectionDialog(
            onDismiss = { showLanguageDialog = false },
            onLanguageSelected = { languageCode ->
                onLanguageSelected(languageCode)
                showLanguageDialog = false
            }
        )
    }
}

@Composable
fun SettingsSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    onClick: () -> Unit,
    showDivider: Boolean = true
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
        }

        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 56.dp),
                color = Color(0xFFE5E5EA),
                thickness = 0.5.dp
            )
        }
    }
}

@Composable
fun AppPromotionItem(
    app: SettingActivity.App,
    onClick: () -> Unit,
    showDivider: Boolean = true
) {
    val context = LocalContext.current

    Column {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Try to load the app icon from drawable resources
            val iconResourceId = remember(app.drawableResource) {
                try {
                    context.resources.getIdentifier(
                        app.drawableResource,
                        "drawable",
                        context.packageName
                    )
                } catch (e: Exception) {
                    android.R.drawable.ic_menu_info_details // fallback
                }
            }

            Image(
                painter = painterResource(
                    id = if (iconResourceId != 0) iconResourceId
                    else android.R.drawable.ic_menu_info_details
                ),
                contentDescription = app.name,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = app.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
                Text(
                    text = app.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF007AFF)
                ),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "Get",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 72.dp),
                color = Color(0xFFE5E5EA),
                thickness = 0.5.dp
            )
        }
    }
}

@Composable
fun LanguageSelectionDialog(
    onDismiss: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val languages = arrayOf("English", "العربية")
    val languageCodes = arrayOf("en", "ar")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "اختر اللغة / Select Language",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                languages.forEachIndexed { index, language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onLanguageSelected(languageCodes[index])
                            }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = language,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}*/

 class SettingActivity : ComponentActivity() {

    companion object {
        const val PREFS_NAME = "CurrencyPrefs"
        const val KEY_CURRENCY = "selected_currency"
        const val DEFAULT_CURRENCY = "USD"
        const val KEY_LANGUAGE = "selected_language"
        const val DEFAULT_LANGUAGE = "en"
        const val KEY_THEME = "app_theme"
        const val THEME_LIGHT = "light"
        const val THEME_DARK = "dark"
        private const val SUPPORT_EMAIL = "support@3rabapp.com"

        val CURRENCIES = arrayOf(
            "USD", "EUR", "GBP", "SAR", "AED",
            "JPY", "CNY", "KWD", "BHD", "QAR",
            "OMR", "EGP", "JOD", "TRY", "MAD",
            "DZD", "TND", "LBP", "IQD", "CAD"
        )

        val CURRENCY_NAMES = arrayOf(
            "دولار أمريكي", "يورو", "جنيه إسترليني", "ريال سعودي", "درهم إماراتي",
            "ين ياباني", "يوان صيني", "دينار كويتي", "دينار بحريني", "ريال قطري",
            "ريال عماني", "جنيه مصري", "دينار أردني", "ليرة تركية", "درهم مغربي",
            "دينار جزائري", "دينار تونسي", "ليرة لبنانية", "دينار عراقي", "دولار كندي"
        )
    }

    // Apps data structure with multilingual support
    data class App(
        val nameEn: String,
        val nameAr: String,
        val drawableResource: String,
        val packageName: String,
        val descriptionEn: String,
        val descriptionAr: String
    )

    private val appsList = listOf(
        App(
            nameEn = "Budget",
            nameAr = "الميزانية",
            drawableResource = "budget",
            packageName = "com.rabapp.mybudget",
            descriptionEn = "Your Ultimate Budget Tracker",
            descriptionAr = "متتبع الميزانية المثالي الخاص بك"
        ),
        App(
            nameEn = "SendSnap",
            nameAr = "سند سناب",
            drawableResource = "sendsnap",
            packageName = "com.threearabapp.Sendsnap",
            descriptionEn = "Send snap for snapchat pranks",
            descriptionAr = "أرسل سناب لمقالب سناب شات"
        ),
        App(
            nameEn = "Period Tracker",
            nameAr = "متتبع الدورة",
            drawableResource = "dawra",
            packageName = "com.arabapp.period_tracker_app",
            descriptionEn = "Track your period",
            descriptionAr = "تتبع دورتك الشهرية"
        ),
        App(
            nameEn = "CleanGuru",
            nameAr = "كلين جورو",
            drawableResource = "cleanguru",
            packageName = "com.arabapps.cleangru",
            descriptionEn = "Clean and organize your phone",
            descriptionAr = "نظف ونظم هاتفك"
        ),
        App(
            nameEn = "Kitaba",
            nameAr = "كتابة",
            drawableResource = "kitaba",
            packageName = "com.kitaba",
            descriptionEn = "Writing and text editor app",
            descriptionAr = "تطبيق الكتابة ومحرر النصوص"
        ),
        App(
            nameEn = "Fitcal",
            nameAr = "فيت كال",
            drawableResource = "fitcal",
            packageName = "com.arabpp.fitcal",
            descriptionEn = "Health and lose weight, gain muscle",
            descriptionAr = "الصحة وفقدان الوزن وبناء العضلات"
        ),
        App(
            nameEn = "Muslim - Qibla",
            nameAr = "مسلم - القبلة",
            drawableResource = "muslim",
            packageName = "com.arabapps.qibla2",
            descriptionEn = "Shows you the Qibla direction accurately",
            descriptionAr = "تعرض لك اتجاه القبلة بدقة"
        ),
        App(
            nameEn = "Speed Test",
            nameAr = "اختبار السرعة",
            drawableResource = "speed",
            packageName = "com.rabapp.networkspeed.android",
            descriptionEn = "Your Ultimate Internet Speed Companion",
            descriptionAr = "رفيقك المثالي لاختبار سرعة الإنترنت"
        ),
        App(
            nameEn = "Zakhrafa",
            nameAr = "زخرفة",
            drawableResource = "zakhrpha",
            packageName = "com.rabapp.zakhrapha",
            descriptionEn = "Arabic text decoration and styling",
            descriptionAr = "زخرفة وتنسيق النصوص العربية"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load saved language
        val savedLanguage = getSavedLanguage()
        updateLocale(savedLanguage)

        setContent {
            MyBudgetTheme {
                SettingsScreen(
                    currentLanguage = savedLanguage,
                    onBackPressed = { finish() },
                    onLanguageSelected = { languageCode ->
                        saveLanguage(languageCode)
                        updateLocale(languageCode)
                        // No need to restart - the UI will update automatically
                    },
                    onRateApp = {
                       // showRateApp()
                    },
                    onShareFeedback = { sendFeedbackEmail() },
                    onHavingIssues = { sendIssuesEmail() },
                    onNotEnjoying = { sendNotEnjoyingEmail() },
                    onShareApp = { shareApp() },
                    onOpenApp = { packageName -> openPlayStoreApp(packageName) },
                    apps = appsList
                )
            }
        }
    }

    private fun getSavedLanguage(): String {
        return getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_LANGUAGE, DEFAULT_LANGUAGE) ?: DEFAULT_LANGUAGE
    }

    private fun saveLanguage(languageCode: String) {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANGUAGE, languageCode)
            .apply()
    }

    private fun updateLocale(languageCode: String) {
        val locale = Locale(languageCode)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        createConfigurationContext(config)
        resources.updateConfiguration(config, resources.displayMetrics)
    }

    /*private fun showRateApp() {
        val reviewManager = ReviewManagerFactory.create(this)
        val request = reviewManager.requestReviewFlow()

        request.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val reviewInfo = task.result
                reviewManager.launchReviewFlow(this, reviewInfo)
                    .addOnCompleteListener {
                        openPlayStoreListing()
                    }
            } else {
                openPlayStoreListing()
            }
        }
    }

    private fun openPlayStoreListing() {
        try {
            startActivity(Intent(Intent.ACTION_VIEW,
                Uri.parse("market://details?id=com.rabapp.mybudget")))
        } catch (e: ActivityNotFoundException) {
            startActivity(Intent(Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=com.rabapp.mybudget")))
        }
    }*/

    private fun sendFeedbackEmail() {
        val subject = "Feedback: App Suggestion"
        val body = "Hello,\n\nI would like to suggest..."
        sendEmail(subject, body)
    }

    private fun sendIssuesEmail() {
        val subject = "Having Issues"
        val body = "Hello,\n\nI'm experiencing issues with the app:\n\n" +
                "Issue description:\n" +
                "- \n\n" +
                "Device information:\n" +
                "- Android version: ${android.os.Build.VERSION.RELEASE}\n" +
                "- Device model: ${android.os.Build.MODEL}\n" +
                "- App version: [Please specify]\n\n" +
                "Please help me resolve this issue.\n\n" +
                "Thank you!"
        sendEmail(subject, body)
    }

    private fun sendNotEnjoyingEmail() {
        val subject = "Not Enjoying the App"
        val body = "Hello,\n\nI'm not enjoying the app experience and would like to provide feedback:\n\n" +
                "What I don't like:\n" +
                "- \n\n" +
                "Suggestions for improvement:\n" +
                "- \n\n" +
                "What would make me enjoy the app more:\n" +
                "- \n\n" +
                "Thank you for listening to user feedback!"
        sendEmail(subject, body)
    }

    private fun sendEmail(subject: String, body: String) {
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$SUPPORT_EMAIL")
            putExtra(Intent.EXTRA_EMAIL, arrayOf(SUPPORT_EMAIL))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }

        try {
            startActivity(Intent.createChooser(emailIntent, "Send email..."))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No email client found.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun shareApp() {
        val appUrl = "https://play.google.com/store/apps/details?id=$packageName"
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Check out this app")
            putExtra(Intent.EXTRA_TEXT, "Download this amazing app from the Play Store: $appUrl")
        }

        try {
            startActivity(Intent.createChooser(shareIntent, "Share via"))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No app available to share", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openPlayStoreApp(packageName: String) {
        Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
            startActivity(this)
        }
    }
}

// Localization helper
object LocalizedStrings {
    fun getString(key: String, language: String): String {
        return when (language) {
            "ar" -> getArabicString(key)
            else -> getEnglishString(key)
        }
    }

    private fun getEnglishString(key: String): String {
        return when (key) {
            "main_settings" -> "Main Settings"
            "language_settings" -> "Language Settings"
            "help_improve" -> "Help us to improve our app"
            "rate_app" -> "Rate Our App"
            "share_feedback" -> "Share Your Feedback"
            "having_issues" -> "Having Issues?"
            "not_enjoying" -> "Not Enjoying the App?"
            "share_app" -> "Share App with Friends"
            "check_apps" -> "Check out our apps"
            "get" -> "Get"
            "cancel" -> "Cancel"
            "select_language" -> "Select Language"
            "english" -> "English"
            "arabic" -> "العربية"
            "language_display" -> "English"
            else -> key
        }
    }

    private fun getArabicString(key: String): String {
        return when (key) {
            "main_settings" -> "الإعدادات الرئيسية"
            "language_settings" -> "إعدادات اللغة"
            "help_improve" -> "ساعدنا في تحسين التطبيق"
            "rate_app" -> "قيم تطبيقنا"
            "share_feedback" -> "شارك ملاحظاتك"
            "having_issues" -> "تواجه مشاكل؟"
            "not_enjoying" -> "لا تستمتع بالتطبيق؟"
            "share_app" -> "شارك التطبيق مع الأصدقاء"
            "check_apps" -> "تحقق من تطبيقاتنا"
            "get" -> "تحميل"
            "cancel" -> "إلغاء"
            "select_language" -> "اختر اللغة"
            "english" -> "English"
            "arabic" -> "العربية"
            "language_display" -> "العربية"
            else -> key
        }
    }

    fun isRTL(language: String): Boolean {
        return language == "ar"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentLanguage: String,
    onBackPressed: () -> Unit,
    onLanguageSelected: (String) -> Unit,
    onRateApp: () -> Unit,
    onShareFeedback: () -> Unit,
    onHavingIssues: () -> Unit,
    onNotEnjoying: () -> Unit,
    onShareApp: () -> Unit,
    onOpenApp: (String) -> Unit,
    apps: List<SettingActivity.App>
) {
    var language by remember { mutableStateOf(currentLanguage) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    val isRTL = LocalizedStrings.isRTL(language)

    // Update language when currentLanguage changes
    LaunchedEffect(currentLanguage) {
        language = currentLanguage
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides if (isRTL) LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = onBackPressed) {
                                Icon(
                                    imageVector = if (isRTL) Icons.Default.KeyboardArrowLeft else Icons.Default.KeyboardArrowRight,
                                    contentDescription = "Back",
                                    tint = Color.Black
                                )
                            }
                            Text(
                                text = LocalizedStrings.getString("main_settings", language),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White
                    )
                )
            }
        ) { paddingValues ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F9FA))
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Language Settings Section
                item {
                    SettingsSection(
                        title = LocalizedStrings.getString("language_settings", language),
                        language = language
                    ) {
                        SettingsItem(
                            icon = Icons.Default.Settings,
                            iconColor = Color(0xFF007AFF),
                            title = LocalizedStrings.getString("language_display", language),
                            onClick = { showLanguageDialog = true },
                            language = language
                        )
                    }
                }

                // Help us improve section
                item {
                    SettingsSection(
                        title = LocalizedStrings.getString("help_improve", language),
                        language = language
                    ) {
                        Column {
                            SettingsItem(
                                icon = Icons.Default.Star,
                                iconColor = Color(0xFFFFD700),
                                title = LocalizedStrings.getString("rate_app", language),
                                onClick = onRateApp,
                                language = language
                            )

                            SettingsItem(
                                icon = Icons.Default.Email,
                                iconColor = Color(0xFF34C759),
                                title = LocalizedStrings.getString("share_feedback", language),
                                onClick = onShareFeedback,
                                language = language
                            )

                            SettingsItem(
                                icon = Icons.Default.Warning,
                                iconColor = Color(0xFFFF9500),
                                title = LocalizedStrings.getString("having_issues", language),
                                onClick = onHavingIssues,
                                language = language
                            )

                            SettingsItem(
                                icon = Icons.Default.Close,
                                iconColor = Color(0xFFFF3B30),
                                title = LocalizedStrings.getString("not_enjoying", language),
                                onClick = onNotEnjoying,
                                language = language
                            )

                            SettingsItem(
                                icon = Icons.Default.Share,
                                iconColor = Color(0xFF007AFF),
                                title = LocalizedStrings.getString("share_app", language),
                                onClick = onShareApp,
                                showDivider = false,
                                language = language
                            )
                        }
                    }
                }

                // Check out our apps section
                item {
                    SettingsSection(
                        title = LocalizedStrings.getString("check_apps", language),
                        language = language
                    ) {
                        Column {
                            apps.forEachIndexed { index, app ->
                                AppPromotionItem(
                                    app = app,
                                    language = language,
                                    onClick = { onOpenApp(app.packageName) },
                                    showDivider = index < apps.size - 1
                                )
                            }
                        }
                    }
                }
            }
        }

        // Language Selection Dialog
        if (showLanguageDialog) {
            LanguageSelectionDialog(
                currentLanguage = language,
                onDismiss = { showLanguageDialog = false },
                onLanguageSelected = { languageCode ->
                    language = languageCode
                    onLanguageSelected(languageCode)
                    showLanguageDialog = false
                }
            )
        }
    }
}

@Composable
fun SettingsSection(
    title: String,
    language: String,
    content: @Composable () -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            content()
        }
    }
}

@Composable
fun SettingsItem(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    language: String,
    onClick: () -> Unit,
    showDivider: Boolean = true
) {
    val isRTL = LocalizedStrings.isRTL(language)

    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Black,
                modifier = Modifier.weight(1f)
            )

            Icon(
                imageVector = if (isRTL) Icons.Default.KeyboardArrowLeft else Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(20.dp)
            )
        }

        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 56.dp),
                color = Color(0xFFE5E5EA),
                thickness = 0.5.dp
            )
        }
    }
}

@Composable
fun AppPromotionItem(
    app: SettingActivity.App,
    language: String,
    onClick: () -> Unit,
    showDivider: Boolean = true
) {
    val context = LocalContext.current
    val appName = if (language == "ar") app.nameAr else app.nameEn
    val appDescription = if (language == "ar") app.descriptionAr else app.descriptionEn

    Column {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Try to load the app icon from drawable resources
            val iconResourceId = remember(app.drawableResource) {
                try {
                    context.resources.getIdentifier(
                        app.drawableResource,
                        "drawable",
                        context.packageName
                    )
                } catch (e: Exception) {
                    android.R.drawable.ic_menu_info_details // fallback
                }
            }

            Image(
                painter = painterResource(
                    id = if (iconResourceId != 0) iconResourceId
                    else android.R.drawable.ic_menu_info_details
                ),
                contentDescription = appName,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = appName,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
                Text(
                    text = appDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF007AFF)
                ),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp)
            ) {
                Text(
                    text = LocalizedStrings.getString("get", language),
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

        if (showDivider) {
            HorizontalDivider(
                modifier = Modifier.padding(start = 72.dp),
                color = Color(0xFFE5E5EA),
                thickness = 0.5.dp
            )
        }
    }
}

@Composable
fun LanguageSelectionDialog(
    currentLanguage: String,
    onDismiss: () -> Unit,
    onLanguageSelected: (String) -> Unit
) {
    val languages = arrayOf(
        LocalizedStrings.getString("english", currentLanguage),
        LocalizedStrings.getString("arabic", currentLanguage)
    )
    val languageCodes = arrayOf("en", "ar")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = LocalizedStrings.getString("select_language", currentLanguage),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column {
                languages.forEachIndexed { index, language ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onLanguageSelected(languageCodes[index])
                            }
                            .padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = language,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )

                        // Show checkmark for current language
                        if (languageCodes[index] == currentLanguage) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = Color(0xFF007AFF),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(LocalizedStrings.getString("cancel", currentLanguage))
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}