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
fun PaymentProcessingScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Processing Payment", "Confirming payment and preparing order status") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Progress", "75%", Modifier.weight(1f)); DemoMetricCard("Security", "Protected", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("STK sent", selected = true); Pill("Waiting PIN", selected = false); Pill("Updating order", selected = false);  } }
            item { ActionCard("Payment request sent", "Enter PIN on your phone when STK Push appears.", "🔐") { navController?.navigate(Routes.SUCCESS) } }
            item { ActionCard("Backend callback", "When Daraja is connected, this screen updates automatically.", "🔄") { navController?.navigate(Routes.SUCCESS) } }
            item { SimpleTopActions(navController, listOf("Show Success" to Routes.SUCCESS, "Retry Payment" to Routes.PAYMENT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
