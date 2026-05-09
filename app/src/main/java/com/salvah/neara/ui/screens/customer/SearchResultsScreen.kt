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
fun SearchResultsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Search Results", "Dynamic results from products, services and businesses") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Matches", "24", Modifier.weight(1f)); DemoMetricCard("Top rated", "12", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Nearest", selected = true); Pill("Best rated", selected = false); Pill("Lowest price", selected = false);  } }
            item { ActionCard("Bamburi Cement 50kg", "Kasarani Hardware • KES 760 • Nairobi", "🏗") { navController?.navigate(Routes.PRODUCT_DETAILS) } }
            item { ActionCard("PVC Plumbing Pipes", "Kitengela Plumbing • KES 450 • Kajiado", "🚿") { navController?.navigate(Routes.PRODUCT_DETAILS) } }
            item { ActionCard("Steel Nails 3 inch", "Ruiru Hardware • KES 250 • Kiambu", "🔩") { navController?.navigate(Routes.PRODUCT_DETAILS) } }
            item { ActionCard("John Plumbing Services", "Kitengela • 4.8 stars • Available now", "🔧") { navController?.navigate(Routes.SERVICE_DETAILS) } }
            item { ActionCard("GreenCut Barber", "Roysambu • trusted grooming service", "✂") { navController?.navigate(Routes.SERVICE_DETAILS) } }
            item { SimpleTopActions(navController, listOf("Map View" to Routes.MAP, "Filters" to Routes.FILTER)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
