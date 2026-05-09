package com.salvah.neara.ui.screens.preview

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun PreviewGalleryScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Preview Gallery", "Developer-only UI gallery for checking screen styling") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Screens", "60+", Modifier.weight(1f)); DemoMetricCard("Theme", "Light", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Auth", selected = true); Pill("Customer", selected = false); Pill("Provider", selected = false); Pill("Admin", selected = false);  } }
            item { ActionCard("Customer dashboard", "Preview user home, cards and search.", "🏠") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { ActionCard("Provider dashboard", "Preview provider metrics and requests.", "🧑‍🔧") { navController?.navigate(Routes.PROVIDER_DASH) } }
            item { ActionCard("Admin dashboard", "Preview operational insights.", "🛠") { navController?.navigate(Routes.ADMIN_DASH) } }
            item { SimpleTopActions(navController, listOf("Home" to Routes.CUSTOMER_HOME, "Settings" to Routes.SETTINGS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
