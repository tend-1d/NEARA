package com.salvah.neara

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.salvah.neara.ui.navigation.AppNavHost
import com.salvah.neara.ui.theme.NearaTheme
import com.salvah.neara.ui.theme.ThemeController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            val context = LocalContext.current
            val view = LocalView.current
            LaunchedEffect(Unit) {
                ThemeController.load(context)
                val controller = WindowInsetsControllerCompat((view.context as Activity).window, view)
                controller.hide(android.view.WindowInsets.Type.statusBars())
                controller.hide(android.view.WindowInsets.Type.navigationBars())
                controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            }
            NearaTheme(darkTheme = ThemeController.darkMode) { AppNavHost() }
        }
    }
}
