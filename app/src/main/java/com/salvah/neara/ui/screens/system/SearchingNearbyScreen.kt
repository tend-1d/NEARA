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
fun SearchingNearbyScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Searching Nearby", "Finding relevant products, services and businesses near you") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Radius", "Dynamic", Modifier.weight(1f)); DemoMetricCard("Mode", "Nearby", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Products", selected = true); Pill("Services", selected = false); Pill("Businesses", selected = false);  } }
            item { ActionCard("Location matching", "Checking county, town and category.", "📍") { navController?.navigate(Routes.RESULTS) } }
            item { ActionCard("Smart ranking", "Distance, rating, availability and relevance.", "🧠") { navController?.navigate(Routes.RESULTS) } }
            item { SimpleTopActions(navController, listOf("Show Results" to Routes.RESULTS, "Filters" to Routes.FILTER)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
