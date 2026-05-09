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
fun BookingConfirmationScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Booking Confirmed", "Your request has been sent to the selected provider") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", "Sent", Modifier.weight(1f)); DemoMetricCard("Reference", "BK-2049", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Awaiting accept", selected = true); Pill("Provider notified", selected = false);  } }
            item { ActionCard("Provider response", "You will see acceptance, ETA and contact details here.", "📨") { navController?.navigate(Routes.TRACKING) } }
            item { ActionCard("Payment later", "Pay after confirmation or completion depending on service type.", "💳") { navController?.navigate(Routes.PAYMENT) } }
            item { SimpleTopActions(navController, listOf("Track Booking" to Routes.TRACKING, "Home" to Routes.CUSTOMER_HOME)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
