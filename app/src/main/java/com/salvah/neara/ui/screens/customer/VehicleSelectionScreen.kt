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
fun VehicleSelectionScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Vehicle Selection", "Choose the right delivery option for your order size") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Options", "4", Modifier.weight(1f)); DemoMetricCard("Best fit", "Pickup", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Bike", selected = true); Pill("Pickup", selected = false); Pill("Canter", selected = false); Pill("Lorry", selected = false);  } }
            item { ActionCard("Motorbike", "Small tools, nails and fittings.", "🏍") { navController?.navigate(Routes.DELIVERY) } }
            item { ActionCard("Pickup", "Cement, pipes, paint and medium orders.", "🛻") { navController?.navigate(Routes.DELIVERY) } }
            item { ActionCard("Lorry", "Sand, ballast and bulky construction materials.", "🚛") { navController?.navigate(Routes.DELIVERY) } }
            item { SimpleTopActions(navController, listOf("Continue" to Routes.DELIVERY, "Summary" to Routes.ORDER_SUMMARY)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
