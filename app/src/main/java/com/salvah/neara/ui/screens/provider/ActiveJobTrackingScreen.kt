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
fun ActiveJobTrackingScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Active Job", "Track current job progress from accepted to completed") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("ETA", "18 min", Modifier.weight(1f)); DemoMetricCard("Status", "On route", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Accepted", selected = true); Pill("On route", selected = false); Pill("Complete", selected = false);  } }
            item { ActionCard("Route", "Use map screen to view location and path.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { ActionCard("Contact customer", "Call or message support path can be connected here.", "☎") {  } }
            item { ActionCard("Complete job", "After service delivery, update earnings and history.", "✅") { navController?.navigate(Routes.EARNINGS) } }
            item { SimpleTopActions(navController, listOf("Map" to Routes.MAP, "Earnings" to Routes.EARNINGS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
