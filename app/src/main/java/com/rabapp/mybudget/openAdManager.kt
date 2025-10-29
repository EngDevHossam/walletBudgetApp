package com.rabapp.mybudget

import android.app.Activity
import android.app.Application
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner

import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd
import java.util.Date
/*

class AppOpenAdManager(
    private val application: Application,
    private val premiumManager: PremiumManager? = null
) : Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    companion object {
        private const val TAG = "AppOpenAdManager"
        private const val AD_UNIT_ID = "ca-app-pub-3940256099942544/9257395921" // Test ID
        // Replace with your real ad unit ID: "ca-app-pub-xxxxxxxxxxxxxxxx/xxxxxxxxxx"
    }

    private var appOpenAd: AppOpenAd? = null
    private var currentActivity: Activity? = null
    private var isLoadingAd = false
    private var isShowingAd = false
    private var loadTime: Long = 0

    init {
        application.registerActivityLifecycleCallbacks(this)
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
        loadAd()
    }

    */
/** Load an app open ad *//*

    private fun loadAd() {
        // Don't load ads for premium users
        if (isPremiumUser()) {
            Log.d(TAG, "✅ User is premium - not loading app open ad")
            return
        }

        // Don't load if already loading or ad exists
        if (isLoadingAd || isAdAvailable()) {
            return
        }

        isLoadingAd = true
        val request = AdRequest.Builder().build()

        AppOpenAd.load(
            application,
            AD_UNIT_ID,
            request,
            AppOpenAd.APP_OPEN_AD_ORIENTATION_PORTRAIT,
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdLoaded(ad: AppOpenAd) {
                    Log.d(TAG, "✅ App Open Ad loaded")
                    appOpenAd = ad
                    isLoadingAd = false
                    loadTime = Date().time
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    Log.d(TAG, "❌ Failed to load App Open Ad: ${loadAdError.message}")
                    isLoadingAd = false
                }
            }
        )
    }

    */
/** Show the ad if available *//*

    private fun showAdIfAvailable() {
        // Don't show ads for premium users
        if (isPremiumUser()) {
            Log.d(TAG, "✅ User is premium - not showing app open ad")
            return
        }

        // Don't show if already showing an ad
        if (isShowingAd) {
            Log.d(TAG, "ℹ️ App Open Ad is already showing")
            return
        }

        // Check if we have an ad and current activity
        if (!isAdAvailable() || currentActivity == null) {
            Log.d(TAG, "ℹ️ App Open Ad not ready or no current activity")
            loadAd()
            return
        }

        Log.d(TAG, "🎬 Showing App Open Ad")

        appOpenAd?.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                Log.d(TAG, "📱 App Open Ad dismissed")
                appOpenAd = null
                isShowingAd = false
                loadAd()
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                Log.d(TAG, "❌ Failed to show App Open Ad: ${adError.message}")
                appOpenAd = null
                isShowingAd = false
                loadAd()
            }

            override fun onAdShowedFullScreenContent() {
                Log.d(TAG, "🎬 App Open Ad showed full screen content")
                isShowingAd = true
            }
        }

        currentActivity?.let { activity ->
            appOpenAd?.show(activity)
        }
    }

    */
/** Check if ad is available and not expired *//*

    private fun isAdAvailable(): Boolean {
        return appOpenAd != null && wasLoadTimeLessThanNHoursAgo(4)
    }

    */
/** Check if the ad was loaded recently (within n hours) *//*

    private fun wasLoadTimeLessThanNHoursAgo(numHours: Long): Boolean {
        val dateDifference = Date().time - loadTime
        val numMilliSecondsPerHour: Long = 3600000
        return dateDifference < numMilliSecondsPerHour * numHours
    }

    */
/** Check if user is premium *//*

    private fun isPremiumUser(): Boolean {
        return premiumManager?.isPremiumUser() ?: false
    }

    // Lifecycle callbacks
    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)
        Log.d(TAG, "🔄 App moved to foreground")
        showAdIfAvailable()
    }

    // Activity lifecycle callbacks
    override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

    override fun onActivityStarted(activity: Activity) {
        currentActivity = activity
    }

    override fun onActivityResumed(activity: Activity) {
        currentActivity = activity
    }

    override fun onActivityPaused(activity: Activity) {}

    override fun onActivityStopped(activity: Activity) {}

    override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

    override fun onActivityDestroyed(activity: Activity) {
        if (currentActivity == activity) {
            currentActivity = null
        }
    }
}


*/
