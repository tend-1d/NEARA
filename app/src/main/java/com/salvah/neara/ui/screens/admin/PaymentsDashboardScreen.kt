package com.salvah.neara.ui.screens.admin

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
fun PaymentsDashboardScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Payments Dashboard", "Monitor payment records, commissions and receipts") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Gross", "KES 2.4M", Modifier.weight(1f)); DemoMetricCard("Fees", "KES 240k", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("M-Pesa", selected = true); Pill("Cash", selected = false); Pill("Refunds", selected = false);  } }
            item { ActionCard("Transaction references", "Receipt numbers and callback status appear here after Daraja integration.", "🧾") {  } }
            item { ActionCard("Platform share", "Service fee and commissions are summarized by month.", "💰") { navController?.navigate(Routes.ADMIN_ANALYTICS) } }
            item { ActionCard("Refund review", "Handle failed payments and support escalations.", "↩") { navController?.navigate(Routes.ADMIN_SUPPORT) } }
            item { SimpleTopActions(navController, listOf("Orders" to Routes.ADMIN_ORDERS, "Dashboard" to Routes.ADMIN_DASH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
