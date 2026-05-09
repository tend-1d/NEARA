package com.salvah.neara.ui.screens.customer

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
fun OrderTrackingScreen(navController: NavController? = null) {
    var showRatingPrompt by remember { mutableStateOf(false) }
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Order Tracking", "Track supplier, provider or delivery route") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("ETA", "22 min", Modifier.weight(1f)); DemoMetricCard("Distance", "4.6 km", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Accepted", selected = true); Pill("On route", selected = false); Pill("Arriving", selected = false);  } }
            item { ActionCard("Live map", "Open route view with MapLibre and OSRM demo routing.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { ActionCard("Finish / Mark Completed", "Confirm completion, then optionally rate the business.", "✅") { showRatingPrompt = true } }
            item { SimpleTopActions(navController, listOf("Open Map" to Routes.MAP, "Order Details" to Routes.ORDER_DETAILS)) }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
    if (showRatingPrompt) {
        AlertDialog(
            onDismissRequest = { showRatingPrompt = false },
            title = { Text("Help others choose trusted businesses") },
            text = { Text("Your order/service has been marked completed. Would you like to rate this business now?") },
            confirmButton = { TextButton(onClick = { showRatingPrompt = false; navController?.navigate(Routes.REVIEW) }) { Text("Rate Now") } },
            dismissButton = { TextButton(onClick = { showRatingPrompt = false; navController?.navigate(Routes.HISTORY) }) { Text("Maybe Later") } }
        )
    }
}
