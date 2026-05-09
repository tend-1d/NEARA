package com.salvah.neara.ui.screens.supplier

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
fun SupplierOrderDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Supplier Order Details", "View item list, customer location and payment status") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Order", "SO-108", Modifier.weight(1f)); DemoMetricCard("Status", "Preparing", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Items", selected = true); Pill("Payment", selected = false); Pill("Delivery", selected = false);  } }
            item { ActionCard("Items requested", "Cement, nails and delivery vehicle selection.", "📦") { navController?.navigate(Routes.DELIVERY_MANAGEMENT) } }
            item { ActionCard("Customer location", "Use map/routing to plan delivery.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { ActionCard("Confirm dispatch", "Mark order picked up and on route.", "🚚") { navController?.navigate(Routes.DELIVERY_MANAGEMENT) } }
            item { SimpleTopActions(navController, listOf("Manage Delivery" to Routes.DELIVERY_MANAGEMENT, "Map" to Routes.MAP)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
