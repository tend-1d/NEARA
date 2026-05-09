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
fun OrdersReceivedScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Orders Received", "Manage customer material orders and delivery status") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("New", "7", Modifier.weight(1f)); DemoMetricCard("Ready", "3", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("New", selected = true); Pill("Preparing", selected = false); Pill("Delivered", selected = false);  } }
            item { ActionCard("Cement order", "10 bags • Kasarani customer • KES 7,600.", "🏗") { navController?.navigate(Routes.SUPPLIER_ORDER_DETAILS) } }
            item { ActionCard("Tools order", "Hammer, nails and shovel • Ruiru customer.", "🧰") { navController?.navigate(Routes.SUPPLIER_ORDER_DETAILS) } }
            item { SimpleTopActions(navController, listOf("Order Details" to Routes.SUPPLIER_ORDER_DETAILS, "Delivery" to Routes.DELIVERY_MANAGEMENT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
