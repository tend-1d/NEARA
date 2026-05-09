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
fun EarningsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Earnings", "Track income, completed jobs and payout history") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Today", "KES 4,500", Modifier.weight(1f)); DemoMetricCard("Month", "KES 68k", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Daily", selected = true); Pill("Weekly", selected = false); Pill("Monthly", selected = false);  } }
            item { ActionCard("Completed jobs", "6 jobs today • average response 11 min.", "✅") { navController?.navigate(Routes.PROVIDER_TRANSACTIONS) } }
            item { ActionCard("Payout status", "Pending, paid and disputed payments appear here.", "💳") { navController?.navigate(Routes.PROVIDER_TRANSACTIONS) } }
            item { SimpleTopActions(navController, listOf("Transactions" to Routes.PROVIDER_TRANSACTIONS, "Subscription" to Routes.SUBSCRIPTION)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
