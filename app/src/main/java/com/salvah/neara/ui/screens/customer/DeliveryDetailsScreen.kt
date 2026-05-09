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
fun DeliveryDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Delivery Details", "Confirm where goods should be delivered") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("County", "Nairobi", Modifier.weight(1f)); DemoMetricCard("Area", "Kasarani", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Home", selected = true); Pill("Site", selected = false); Pill("Shop", selected = false);  } }
            item { ActionCard("Delivery address", "Use registered location or type construction site details.", "📍") { navController?.navigate(Routes.PAYMENT) } }
            item { ActionCard("Recipient contact", "Add phone number for driver or supplier communication.", "☎") { navController?.navigate(Routes.PAYMENT) } }
            item { ActionCard("Instructions", "Gate, landmark, floor or site contact person.", "📝") { navController?.navigate(Routes.PAYMENT) } }
            item { SimpleTopActions(navController, listOf("Proceed to Payment" to Routes.PAYMENT, "Map Preview" to Routes.MAP)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
