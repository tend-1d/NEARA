package com.salvah.neara.ui.screens.account

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg
import com.salvah.neara.ui.theme.ThemeController

@Composable
fun SettingsScreen(navController: NavController? = null) {
    val context = LocalContext.current
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Settings", "Edit profile, theme, security and session controls") }
            item {
                ProfessionalCard(Modifier.padding(18.dp)) {
                    Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text("Dark mode", style = MaterialTheme.typography.titleMedium)
                            Text("Switch the app interface between light and dark mode.", style = MaterialTheme.typography.bodySmall)
                        }
                        Switch(
                            checked = ThemeController.darkMode,
                            onCheckedChange = { ThemeController.setDarkMode(context, it) }
                        )
                    }
                }
            }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Theme", if (ThemeController.darkMode) "Dark" else "Light", Modifier.weight(1f)); DemoMetricCard("Mode", "Full screen", Modifier.weight(1f)) } }
            item { ActionCard("Edit profile", "Update username, email, county, town and profile photo.", "👤") { navController?.navigate(Routes.PROFILE) } }
            item { ActionCard("Reset password", "Send a secure reset link to your email.", "🔐") { navController?.navigate(Routes.FORGOT) } }
            item { ActionCard("Support", "Report issues, complaints and delivery concerns.", "🛟") { navController?.navigate(Routes.SUPPORT) } }
            item { ActionCard("Logout", "End your session and return to login.", "🚪") {
                FirebaseAuth.getInstance().signOut()
                Toast.makeText(context, "Logged out", Toast.LENGTH_SHORT).show()
                navController?.navigate(Routes.LOGIN) { popUpTo(0) }
            } }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
