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
fun SubscriptionScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Subscription", "Support the platform and keep growing your customer reach") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Served", "20+", Modifier.weight(1f)); DemoMetricCard("Plan", "Growth", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Starter", selected = true); Pill("Growth", selected = false); Pill("Business", selected = false);  } }
            item { ActionCard("Friendly message", "You’ve started growing with us—now support us by subscribing to keep getting more customers.", "🤝") {  } }
            item { ActionCard("Visibility boost", "Higher plans improve priority, analytics and business exposure.", "🚀") {  } }
            item { SimpleTopActions(navController, listOf("Earnings" to Routes.EARNINGS, "Dashboard" to Routes.PROVIDER_DASH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
