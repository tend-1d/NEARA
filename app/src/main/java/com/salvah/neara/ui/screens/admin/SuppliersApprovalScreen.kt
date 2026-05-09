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
fun SuppliersApprovalScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Supplier Approvals", "Approve hardware shops and material suppliers") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Pending", "12", Modifier.weight(1f)); DemoMetricCard("Verified", "108", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Hardware", selected = true); Pill("Materials", selected = false); Pill("Tools", selected = false);  } }
            item { ActionCard("Kasarani Hardware", "Shop photo, product list and location submitted.", "🏪") {  } }
            item { ActionCard("Ruiru Hardware", "Tools and plumbing materials submitted.", "🧰") {  } }
            item { ActionCard("Stock verification", "Admin can flag fake stock or unreliable suppliers.", "📦") {  } }
            item { SimpleTopActions(navController, listOf("Provider Approvals" to Routes.ADMIN_PROVIDER_APPROVALS, "Suggestions" to Routes.ADMIN_SUGGESTIONS)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
