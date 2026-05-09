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
fun RatingsReviewScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Ratings & Reviews", "Rate completed orders and help others avoid poor services") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Rating", "5.0", Modifier.weight(1f)); DemoMetricCard("Discount", "2%", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Service", selected = true); Pill("Product", selected = false); Pill("Supplier", selected = false);  } }
            item { ActionCard("Star rating", "Tap stars after a completed order to rate the experience.", "⭐") {  } }
            item { ActionCard("Review note", "Leave a short review about quality, speed and reliability.", "✍") {  } }
            item { ActionCard("Reward", "Small discount is unlocked after valid rating.", "🎁") { navController?.navigate(Routes.DISCOUNTS) } }
            item { SimpleTopActions(navController, listOf("Order History" to Routes.HISTORY, "Home" to Routes.CUSTOMER_HOME)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
