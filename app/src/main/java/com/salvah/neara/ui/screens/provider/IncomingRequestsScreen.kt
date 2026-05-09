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
fun IncomingRequestsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Incoming Requests", "New customer jobs that match your service category and location") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("New", "4", Modifier.weight(1f)); DemoMetricCard("Urgent", "1", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Accept", selected = true); Pill("Reject", selected = false); Pill("Schedule", selected = false);  } }
            item { ActionCard("Leak repair", "Customer in Kitengela • 2.1 km away • KES 1,500 estimate.", "🔧") { navController?.navigate(Routes.JOB_DETAILS) } }
            item { ActionCard("Electrical fault", "Customer in Kasarani • urgent request.", "⚡") { navController?.navigate(Routes.JOB_DETAILS) } }
            item { SimpleTopActions(navController, listOf("Job Details" to Routes.JOB_DETAILS, "Active Job" to Routes.ACTIVE_JOB)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
