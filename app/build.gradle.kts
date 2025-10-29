plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    kotlin("kapt")
}

android {
    namespace = "com.rabapp.mybudget"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rabapp.mybudget"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation ("androidx.compose.material:material-icons-extended:1.7.8")

    implementation ("androidx.core:core-splashscreen:1.0.1")
    implementation ("com.intuit.sdp:sdp-android:1.1.0")
    implementation ("androidx.room:room-runtime:$2.6.1")
    implementation(libs.androidx.room.common)
    implementation ("com.google.android.play:review:2.0.1")
    implementation ("com.google.android.play:review-ktx:2.0.1")
    implementation(libs.annotations)
    implementation(libs.annotations)
    implementation(libs.annotations)
    implementation(libs.androidx.lifecycle.process)
    implementation(libs.androidx.foundation.android)
    kapt ("androidx.room:room-compiler:2.6.1")
    implementation ("com.google.android.gms:play-services-location:21.2.0")

    implementation ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    // Kotlin Extensions and Coroutines support for Room
    implementation ("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
   // implementation ("androidx.compose.material:material-icons-extended:1.5.4")
    implementation ("com.google.android.gms:play-services-ads:22.5.0")
    implementation ("androidx.compose.ui:ui-viewbinding:1.5.4")

    implementation ("androidx.room:room-ktx:2.6.1")
    implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation ("androidx.compose.runtime:runtime-livedata:1.5.4")
//    implementation ("com.github.PhilJay:MPAndroidChart:v3.1.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}