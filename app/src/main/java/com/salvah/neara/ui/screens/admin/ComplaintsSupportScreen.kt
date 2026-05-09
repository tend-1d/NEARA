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
fun ComplaintsSupportScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Complaints & Support", "Resolve customer, provider and supplier issues") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Open", "24", Modifier.weight(1f)); DemoMetricCard("Resolved", "310", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Payment", selected = true); Pill("Service", selected = false); Pill("Delivery", selected = false);  } }
            item { ActionCard("Late delivery", "Supplier delayed cement order by 3 hours.", "🚚") { navController?.navigate(Routes.ADMIN_ORDERS) } }
            item { ActionCard("Poor service", "Customer rated provider 1 star with reason.", "⭐") { navController?.navigate(Routes.ADMIN_USERS) } }
            item { ActionCard("Refund review", "Verify transaction before refund decision.", "↩") { navController?.navigate(Routes.ADMIN_PAYMENTS) } }
            item { SimpleTopActions(navController, listOf("Orders" to Routes.ADMIN_ORDERS, "Payments" to Routes.ADMIN_PAYMENTS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
