package com.arjundixit.callmind

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.arjundixit.callmind.ui.theme.CallMindTheme
import com.arjundixit.callmind.ui.welcome.WelcomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CallMindTheme {
                WelcomeScreen(versionName = BuildConfig.VERSION_NAME)
            }
        }
    }
}
