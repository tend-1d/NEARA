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
fun BusinessSuggestionsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Business Suggestions", "Use search demand to decide what businesses to recruit") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Missing areas", "7", Modifier.weight(1f)); DemoMetricCard("High demand", "Cement", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Recruit", selected = true); Pill("Promote", selected = false); Pill("Verify", selected = false);  } }
            item { ActionCard("Tiles suppliers needed", "Many users searched tiles in Rongai with few results.", "🧱") {  } }
            item { ActionCard("Barbers in Kitengela", "High grooming search volume and low provider density.", "✂") {  } }
            item { ActionCard("Hardware in Kisumu", "Construction materials demand rising.", "🏪") {  } }
            item { SimpleTopActions(navController, listOf("Analytics" to Routes.ADMIN_ANALYTICS, "Approvals" to Routes.ADMIN_SUPPLIER_APPROVALS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
