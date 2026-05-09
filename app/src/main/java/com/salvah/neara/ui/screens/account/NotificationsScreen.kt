package com.salvah.neara.ui.screens.account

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
fun NotificationsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Notifications", "Track order alerts, provider responses and platform updates") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Unread", "3", Modifier.weight(1f)); DemoMetricCard("Today", "5", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Orders", selected = true); Pill("Offers", selected = false); Pill("System", selected = false);  } }
            item { ActionCard("Order accepted", "Kasarani Hardware accepted your order.", "✅") { navController?.navigate(Routes.ORDER_DETAILS) } }
            item { ActionCard("Provider nearby", "John Plumbing Services is on the way.", "📍") { navController?.navigate(Routes.TRACKING) } }
            item { ActionCard("Reward unlocked", "You earned a small discount after rating.", "🎁") { navController?.navigate(Routes.DISCOUNTS) } }
            item { SimpleTopActions(navController, listOf("Orders" to Routes.HISTORY, "Support" to Routes.SUPPORT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
