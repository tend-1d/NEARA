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
fun OrderSuccessScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Order Successful", "Your request has been completed successfully") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", "Done", Modifier.weight(1f)); DemoMetricCard("Reward", "2%", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Completed", selected = true); Pill("Rated", selected = false); Pill("Rewarded", selected = false);  } }
            item { ActionCard("Rate provider", "Give a rating to help other customers choose trusted shops.", "⭐") { navController?.navigate(Routes.REVIEW) } }
            item { ActionCard("Order record", "Saved under your monthly transaction history.", "🧾") { navController?.navigate(Routes.HISTORY) } }
            item { SimpleTopActions(navController, listOf("Rate Now" to Routes.REVIEW, "Back Home" to Routes.CUSTOMER_HOME)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
