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
fun ProvidersApprovalScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Provider Approvals", "Review provider identity, category and location before activation") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Pending", "18", Modifier.weight(1f)); DemoMetricCard("Approved", "192", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Pending", selected = true); Pill("Approved", selected = false); Pill("Rejected", selected = false);  } }
            item { ActionCard("John Plumbing Services", "ID uploaded • Kitengela • Plumbing.", "🔧") {  } }
            item { ActionCard("PowerFix Ltd", "Business proof • Kasarani • Electrical.", "⚡") {  } }
            item { ActionCard("Verification rules", "Only approved providers appear in nearby search.", "✅") {  } }
            item { SimpleTopActions(navController, listOf("Supplier Approvals" to Routes.ADMIN_SUPPLIER_APPROVALS, "Users" to Routes.ADMIN_USERS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
