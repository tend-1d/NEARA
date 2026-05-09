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
fun OrderDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Order Details", "Full details of selected order or service booking") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Ref", "ORD-2401", Modifier.weight(1f)); DemoMetricCard("Status", "Delivered", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Supplier", selected = true); Pill("Payment", selected = false); Pill("Route", selected = false);  } }
            item { ActionCard("Items", "10 bags cement, nails and delivery service.", "📦") { navController?.navigate(Routes.CART) } }
            item { ActionCard("Payment details", "Amount, platform fee, receipt and transaction date.", "💳") { navController?.navigate(Routes.PAYMENT) } }
            item { ActionCard("Route summary", "Supplier to customer location with ETA and distance.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { SimpleTopActions(navController, listOf("Track Again" to Routes.TRACKING, "Review" to Routes.REVIEW)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
