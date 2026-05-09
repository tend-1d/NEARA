package com.salvah.neara.ui.screens.provider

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
fun JobDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Job Details", "Review customer request before accepting") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Distance", "2.1 km", Modifier.weight(1f)); DemoMetricCard("Offer", "KES 1,500", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Customer", selected = true); Pill("Route", selected = false); Pill("Payment", selected = false);  } }
            item { ActionCard("Problem summary", "Kitchen sink leakage with photo evidence.", "📝") { navController?.navigate(Routes.ACTIVE_JOB) } }
            item { ActionCard("Customer location", "Open map to estimate route and arrival time.", "🗺") { navController?.navigate(Routes.MAP) } }
            item { ActionCard("Completion", "Mark job complete after customer confirmation.", "✅") { navController?.navigate(Routes.EARNINGS) } }
            item { SimpleTopActions(navController, listOf("Accept Job" to Routes.ACTIVE_JOB, "Map" to Routes.MAP)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
