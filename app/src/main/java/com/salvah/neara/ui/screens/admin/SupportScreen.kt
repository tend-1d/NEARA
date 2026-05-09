package com.salvah.neara.ui.screens.admin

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
fun SupportScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Admin Support", "Internal support queue and operational notes") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Tickets", "24", Modifier.weight(1f)); DemoMetricCard("Urgent", "3", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Open", selected = true); Pill("In review", selected = false); Pill("Closed", selected = false);  } }
            item { ActionCard("Payment complaint", "Customer claims STK was paid but order pending.", "💳") { navController?.navigate(Routes.ADMIN_PAYMENTS) } }
            item { ActionCard("Provider complaint", "Poor service report requires moderation.", "⚠") { navController?.navigate(Routes.ADMIN_USERS) } }
            item { SimpleTopActions(navController, listOf("Complaints" to Routes.ADMIN_SUPPORT, "Dashboard" to Routes.ADMIN_DASH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
