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
fun VerificationPendingScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Verification Pending", "Your provider or supplier profile is under review") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", "Pending", Modifier.weight(1f)); DemoMetricCard("ETA", "24 hrs", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("ID check", selected = true); Pill("Location check", selected = false); Pill("Admin approval", selected = false);  } }
            item { ActionCard("Review process", "Admin confirms documents, location and category.", "✅") { navController?.navigate(Routes.PROVIDER_DASH) } }
            item { ActionCard("Visibility", "Approved businesses appear in nearby search.", "👁") { navController?.navigate(Routes.PROVIDER_DASH) } }
            item { SimpleTopActions(navController, listOf("Dashboard" to Routes.PROVIDER_DASH, "Support" to Routes.SUPPORT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
