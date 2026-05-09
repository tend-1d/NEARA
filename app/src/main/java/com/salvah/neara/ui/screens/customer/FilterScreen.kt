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
fun FilterScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Filters", "Narrow results by county, town, service type, rating and availability") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("County", "47", Modifier.weight(1f)); DemoMetricCard("Types", "Products + Services", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("County", selected = true); Pill("Town", selected = false); Pill("Rating", selected = false); Pill("Available", selected = false);  } }
            item { ActionCard("County selector", "Choose a county to avoid spelling mistakes.", "📍") { navController?.navigate(Routes.RESULTS) } }
            item { ActionCard("Availability", "Show only available providers and stocked products.", "✅") { navController?.navigate(Routes.RESULTS) } }
            item { SimpleTopActions(navController, listOf("Apply Filter" to Routes.RESULTS, "Search" to Routes.SEARCH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
