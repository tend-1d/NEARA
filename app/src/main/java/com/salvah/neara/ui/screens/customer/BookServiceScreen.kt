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
fun BookServiceScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Book Service", "Tell the provider what you need and confirm a visit") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Call-out", "KES 500", Modifier.weight(1f)); DemoMetricCard("ETA", "30 min", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Today", selected = true); Pill("Urgent", selected = false); Pill("Schedule", selected = false);  } }
            item { ActionCard("Problem description", "Add details such as leakage, wiring fault, haircut style or repair need.", "✍") { navController?.navigate(Routes.BOOKING_CONFIRM) } }
            item { ActionCard("Preferred time", "Choose immediate service or a scheduled visit.", "⏱") { navController?.navigate(Routes.BOOKING_CONFIRM) } }
            item { SimpleTopActions(navController, listOf("Confirm Booking" to Routes.BOOKING_CONFIRM, "Track Provider" to Routes.TRACKING)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
