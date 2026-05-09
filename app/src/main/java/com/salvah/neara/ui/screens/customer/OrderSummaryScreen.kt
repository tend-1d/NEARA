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
fun OrderSummaryScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Order Summary", "Confirm items, delivery, fees and supplier details") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Subtotal", "KES 8,100", Modifier.weight(1f)); DemoMetricCard("Delivery", "KES 360", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Confirm", selected = true); Pill("Pay", selected = false); Pill("Track", selected = false);  } }
            item { ActionCard("Supplier", "Kasarani Hardware will prepare your items.", "🏪") { navController?.navigate(Routes.DELIVERY) } }
            item { ActionCard("Delivery details", "Confirm county, town, estate and phone contact.", "📍") { navController?.navigate(Routes.DELIVERY) } }
            item { ActionCard("Payment", "Proceed to secure payment screen.", "💳") { navController?.navigate(Routes.PAYMENT) } }
            item { SimpleTopActions(navController, listOf("Delivery Details" to Routes.DELIVERY, "Payment" to Routes.PAYMENT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
