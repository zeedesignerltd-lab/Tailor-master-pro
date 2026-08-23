package com.tailormaster.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModelProvider
import com.tailormaster.pro.ui.navigation.AppNavGraph
import com.tailormaster.pro.ui.theme.TailorMasterProTheme
import com.tailormaster.pro.viewmodel.CustomerViewModel
import com.tailormaster.pro.viewmodel.OrderViewModel
import com.tailormaster.pro.viewmodel.ViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as TailorApp
        val factory = ViewModelFactory(app.repository)
        val customerVm = ViewModelProvider(this, factory)[CustomerViewModel::class.java]
        val orderVm = ViewModelProvider(this, factory)[OrderViewModel::class.java]

        setContent {
            var darkMode by remember { mutableStateOf(false) }
            TailorMasterProTheme(darkTheme = darkMode) {
                AppNavGraph(
                    customerVm = customerVm,
                    orderVm = orderVm,
                    darkMode = darkMode,
                    onDarkModeChange = { darkMode = it }
                )
            }
        }
    }
}
