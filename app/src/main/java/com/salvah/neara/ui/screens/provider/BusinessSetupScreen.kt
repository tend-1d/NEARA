package com.salvah.neara.ui.screens.provider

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
fun BusinessSetupScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Business Setup", "Complete services, pricing, hours and profile details") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Step", "3/3", Modifier.weight(1f)); DemoMetricCard("Profile", "80%", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Pricing", selected = true); Pill("Hours", selected = false); Pill("Photos", selected = false);  } }
            item { ActionCard("Service list", "Add services such as pipe repair, haircut, wiring or cleaning.", "🧰") { navController?.navigate(Routes.ADD_SERVICE) } }
            item { ActionCard("Availability", "Control whether you appear in nearby search.", "🟢") { navController?.navigate(Routes.AVAILABILITY) } }
            item { SimpleTopActions(navController, listOf("Go Dashboard" to Routes.PROVIDER_DASH, "Add Service" to Routes.ADD_SERVICE)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
