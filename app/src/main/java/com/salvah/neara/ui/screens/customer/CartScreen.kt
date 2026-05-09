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
fun CartScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Cart", "Review selected materials and service items before checkout") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Items", "6", Modifier.weight(1f)); DemoMetricCard("Total", "KES 12,210", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Materials", selected = true); Pill("Tools", selected = false); Pill("Services", selected = true);  } }
            item { ActionCard("Bamburi Cement 50kg", "10 bags • KES 7,600", "🏗") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("Steel nails", "2 packets • KES 500", "🔩") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("PVC Plumbing Pipes", "2 units • KES 900", "🚿") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("Shovel / Jembe", "1 unit • KES 850", "⛏️") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("PVC Plumbing Pipes", "2 units • KES 900", "🚿") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("Plumbing Service", "John Plumbing • KES 2,000", "🔧") { navController?.navigate(Routes.ORDER_SUMMARY) } }
            item { ActionCard("Delivery estimate", "Pickup delivery recommended.", "🚚") { navController?.navigate(Routes.VEHICLE) } }
            item { SimpleTopActions(navController, listOf("Order Summary" to Routes.ORDER_SUMMARY, "Continue Shopping" to Routes.CUSTOMER_HOME)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
