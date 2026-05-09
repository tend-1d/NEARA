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
fun AnalyticsChartsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Analytics Charts", "Demand intelligence for products, services and locations") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Top search", "Cement", Modifier.weight(1f)); DemoMetricCard("Missing", "Tiles", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Products", selected = true); Pill("Services", selected = false); Pill("Locations", selected = false);  } }
            item { ActionCard("Most searched products", "Cement, nails, pipes, hammer and jembe demand.", "📈") {  } }
            item { ActionCard("Most requested services", "Plumber, electrician, barber and mason trends.", "📊") {  } }
            item { ActionCard("Business gaps", "Searches without results tell admin what businesses to add.", "🧠") { navController?.navigate(Routes.ADMIN_SUGGESTIONS) } }
            item { SimpleTopActions(navController, listOf("Suggestions" to Routes.ADMIN_SUGGESTIONS, "Dashboard" to Routes.ADMIN_DASH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
