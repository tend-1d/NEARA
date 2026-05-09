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
fun EmptyStateScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("No Results Yet", "No matching product or service was found for this search") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Results", "0", Modifier.weight(1f)); Spacer(Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Try again", selected = true); Pill("Expand area", selected = false);  } }
            item { ActionCard("Try a different word", "Search cement, nails, plumber or barber.", "🔍") { navController?.navigate(Routes.SEARCH) } }
            item { ActionCard("Expand location", "Search nearby towns or whole county.", "📍") { navController?.navigate(Routes.FILTER) } }
            item { SimpleTopActions(navController, listOf("Search" to Routes.SEARCH, "Business Directory" to Routes.BUSINESS_DIR)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
