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
fun ServicesManagementScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Services Management", "Control what customers can request from you") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Services", "5", Modifier.weight(1f)); DemoMetricCard("Active", "4", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Edit", selected = true); Pill("Pause", selected = false); Pill("Promote", selected = false);  } }
            item { ActionCard("Pipe repair", "KES 1,500 • active • 4.8 stars.", "🔧") { navController?.navigate(Routes.ADD_SERVICE) } }
            item { ActionCard("Emergency call-out", "KES 500 • available today.", "🚨") { navController?.navigate(Routes.ADD_SERVICE) } }
            item { SimpleTopActions(navController, listOf("Add Service" to Routes.ADD_SERVICE, "Availability" to Routes.AVAILABILITY)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
