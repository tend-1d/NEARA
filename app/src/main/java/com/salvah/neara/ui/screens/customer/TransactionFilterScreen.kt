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
fun TransactionFilterScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Monthly Transactions", "Select a month to view saved orders, payments and records") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Months", "12", Modifier.weight(1f)); DemoMetricCard("Records", "36", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Jan", selected = true); Pill("Feb", selected = false); Pill("Mar", selected = false); Pill("Apr", selected = false);  } }
            item { ActionCard("January records", "Orders, M-Pesa receipts and completed services.", "🗓") { navController?.navigate(Routes.HISTORY) } }
            item { ActionCard("Payment IDs", "Safaricom receipt IDs can appear here after Daraja integration.", "🧾") { navController?.navigate(Routes.ORDER_DETAILS) } }
            item { SimpleTopActions(navController, listOf("View Orders" to Routes.HISTORY, "Payments" to Routes.ADMIN_PAYMENTS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
