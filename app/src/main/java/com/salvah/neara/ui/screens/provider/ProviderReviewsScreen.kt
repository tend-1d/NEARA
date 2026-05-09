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
fun ProviderReviewsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Provider Reviews", "Monitor trust, ratings and customer feedback") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Rating", "4.8", Modifier.weight(1f)); DemoMetricCard("Reviews", "96", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("5 star", selected = true); Pill("Recent", selected = false); Pill("Critical", selected = false);  } }
            item { ActionCard("Great service", "Fast response and clean work.", "⭐") {  } }
            item { ActionCard("Reliable provider", "Arrived on time and explained costs clearly.", "⭐") {  } }
            item { ActionCard("Improve", "One customer requested faster confirmation.", "📌") {  } }
            item { SimpleTopActions(navController, listOf("Dashboard" to Routes.PROVIDER_DASH, "Earnings" to Routes.EARNINGS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
