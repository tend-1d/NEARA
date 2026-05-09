package com.salvah.neara.ui.screens.account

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
fun CustomerSupportScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Customer Support", "Report issues, request help and follow dispute progress") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Open tickets", "2", Modifier.weight(1f)); DemoMetricCard("Resolved", "14", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Order issue", selected = true); Pill("Payment", selected = false); Pill("Provider", selected = false);  } }
            item { ActionCard("Report problem", "Submit order issue, poor service or missing delivery.", "🛟") {  } }
            item { ActionCard("Refund request", "Attach payment reference and order details.", "💳") { navController?.navigate(Routes.ORDER_DETAILS) } }
            item { ActionCard("FAQ", "Common help topics for booking, orders and ratings.", "❓") {  } }
            item { SimpleTopActions(navController, listOf("Order History" to Routes.HISTORY, "Profile" to Routes.PROFILE)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
