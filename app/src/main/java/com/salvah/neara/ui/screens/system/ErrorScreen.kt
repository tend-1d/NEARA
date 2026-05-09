package com.salvah.neara.ui.screens.system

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
fun ErrorScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Something Went Wrong", "The app could not complete that action") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", "Error", Modifier.weight(1f)); Spacer(Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Retry", selected = true); Pill("Support", selected = false);  } }
            item { ActionCard("Retry action", "Check internet and try again.", "🔁") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { ActionCard("Contact support", "Open support ticket for help.", "🛟") { navController?.navigate(Routes.SUPPORT) } }
            item { SimpleTopActions(navController, listOf("Retry" to Routes.CUSTOMER_HOME, "Support" to Routes.SUPPORT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
