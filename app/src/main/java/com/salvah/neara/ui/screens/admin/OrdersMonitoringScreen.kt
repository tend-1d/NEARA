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
fun OrdersMonitoringScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Orders Monitoring", "Track platform bookings, orders and fulfillment status") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Pending", "48", Modifier.weight(1f)); DemoMetricCard("Delivered", "430", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Pending", selected = true); Pill("On route", selected = false); Pill("Completed", selected = false);  } }
            item { ActionCard("Material order", "Cement order from Kasarani Hardware.", "🏗") { navController?.navigate(Routes.SUPPLIER_ORDER_DETAILS) } }
            item { ActionCard("Service booking", "Plumber request in Kitengela.", "🔧") { navController?.navigate(Routes.JOB_DETAILS) } }
            item { ActionCard("Disputed order", "Customer reported late delivery.", "⚠") { navController?.navigate(Routes.ADMIN_SUPPORT) } }
            item { SimpleTopActions(navController, listOf("Payments" to Routes.ADMIN_PAYMENTS, "Analytics" to Routes.ADMIN_ANALYTICS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
