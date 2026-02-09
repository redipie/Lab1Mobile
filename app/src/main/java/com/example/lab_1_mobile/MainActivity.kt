package com.example.lab_1_mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.lab_1_mobile.ui.BusinessCardScreen
import com.example.lab_1_mobile.ui.theme.Lab_1_MobileTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab_1_MobileTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    BusinessCardScreen()
                }
            }
        }
    }
}