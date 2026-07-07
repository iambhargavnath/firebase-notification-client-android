package com.iambhargavnath.firebasenotification

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.iambhargavnath.firebasenotification.ui.screen.HomeScreen
import com.iambhargavnath.firebasenotification.ui.theme.FirebaseNotificationTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirebaseNotificationTheme {
                HomeScreen()
            }
        }
    }
}