package com.example.offlinelearn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.offlinelearn.ui.screens.AppNavHost
import com.example.offlinelearn.ui.theme.OfflineLearnTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OfflineLearnTheme {
                AppNavHost()
            }
        }
    }
}
