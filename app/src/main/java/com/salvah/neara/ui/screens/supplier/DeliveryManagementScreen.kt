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
fun DeliveryManagementScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Delivery Management", "Track preparation, dispatch and completion of material orders") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Deliveries", "5", Modifier.weight(1f)); DemoMetricCard("On route", "2", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Preparing", selected = true); Pill("On route", selected = false); Pill("Delivered", selected = false);  } }
            item { ActionCard("Assign vehicle", "Bike, pickup, canter or lorry depending on order.", "🚚") { navController?.navigate(Routes.VEHICLE) } }
            item { ActionCard("Route summary", "OSRM demo route gives ETA and distance.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { ActionCard("Complete delivery", "Close order and update sales summary.", "✅") { navController?.navigate(Routes.PRODUCT_LIST) } }
            item { SimpleTopActions(navController, listOf("Map" to Routes.MAP, "Orders" to Routes.ORDERS_RECEIVED)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
