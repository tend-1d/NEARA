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
fun ProviderTransactionHistoryScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Provider Transactions", "Filter earnings and job records by month") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("January", "KES 42k", Modifier.weight(1f)); DemoMetricCard("Jobs", "28", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Jan", selected = true); Pill("Feb", selected = false); Pill("Mar", selected = false);  } }
            item { ActionCard("January jobs", "Plumbing repairs, call-outs and installations.", "🗓") { navController?.navigate(Routes.JOB_DETAILS) } }
            item { ActionCard("Receipts", "Transaction references and customer IDs after payment integration.", "🧾") { navController?.navigate(Routes.EARNINGS) } }
            item { SimpleTopActions(navController, listOf("Earnings" to Routes.EARNINGS, "Job Details" to Routes.JOB_DETAILS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
