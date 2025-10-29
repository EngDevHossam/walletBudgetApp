package com.rabapp.mybudget

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
      /*  val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition { true }*/

        setContent {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White), // Choose your background color
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.splash_image),
                        contentDescription = "Splash Image",
                        modifier = Modifier.fillMaxSize(0.5f), // Adjust size as needed
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(16.dp)) // Add some space between image and text

                    Text(
                        text = "Wallet",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF07492B)
                    )

                    Text(
                        text = "budget", // Replace with your app name
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF07492B)
                    )
                }
            }
        }

        // Start MainActivity after delay
        android.os.Handler(mainLooper).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 1500)
    }




    }
