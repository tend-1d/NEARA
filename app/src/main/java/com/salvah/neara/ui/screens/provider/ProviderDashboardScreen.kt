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
fun ProviderDashboardScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Provider Dashboard", "Manage jobs, availability, earnings and customer requests") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Today jobs", "6", Modifier.weight(1f)); DemoMetricCard("Rating", "4.8", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Earnings", "KES 8.2k", Modifier.weight(1f)); DemoMetricCard("Online", "Yes", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Online", selected = true); Pill("Verified", selected = false); Pill("Nearby", selected = false);  } }
            item { ActionCard("Incoming requests", "Accept or reject nearby customer service requests.", "📨") { navController?.navigate(Routes.INCOMING) } }
            item { ActionCard("Active job", "Track current customer visit and completion status.", "🧭") { navController?.navigate(Routes.ACTIVE_JOB) } }
            item { ActionCard("Services management", "Add, edit and price your services.", "🧰") { navController?.navigate(Routes.SERVICE_MANAGE) } }
            item { ActionCard("Earnings", "View payouts, transactions and monthly records.", "💰") { navController?.navigate(Routes.EARNINGS) } }
            item { SimpleTopActions(navController, listOf("Requests" to Routes.INCOMING, "Availability" to Routes.AVAILABILITY, "Reviews" to Routes.PROVIDER_REVIEWS, "Subscription" to Routes.SUBSCRIPTION)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
