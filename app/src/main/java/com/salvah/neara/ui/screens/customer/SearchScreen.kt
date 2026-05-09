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
fun SearchScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Search", "Find products, services and businesses using words, categories and location") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Live query", "Ready", Modifier.weight(1f)); DemoMetricCard("Location", "County + town", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Products", selected = true); Pill("Services", selected = false); Pill("Businesses", selected = false);  } }
            item { ActionCard("Type search keywords", "Try cement, plumber, nails, barber or hardware.", "🔍") { navController?.navigate(Routes.RESULTS) } }
            item { ActionCard("Open filters", "Refine by county, town, rating and availability.", "⚙") { navController?.navigate(Routes.FILTER) } }
            item { SimpleTopActions(navController, listOf("Results" to Routes.RESULTS, "Business Directory" to Routes.BUSINESS_DIR)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
