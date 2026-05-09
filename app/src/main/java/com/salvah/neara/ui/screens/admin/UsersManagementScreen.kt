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
fun UsersManagementScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Users Management", "Monitor registered customers and business accounts") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Customers", "920", Modifier.weight(1f)); DemoMetricCard("Providers", "210", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Customers", selected = true); Pill("Providers", selected = false); Pill("Suppliers", selected = false);  } }
            item { ActionCard("Customer accounts", "Email, role, county, town and activity status.", "👤") {  } }
            item { ActionCard("Provider accounts", "Verification, ratings and completed jobs.", "🧑‍🔧") { navController?.navigate(Routes.ADMIN_PROVIDER_APPROVALS) } }
            item { ActionCard("Supplier accounts", "Shop details, product count and delivery status.", "🏪") { navController?.navigate(Routes.ADMIN_SUPPLIER_APPROVALS) } }
            item { SimpleTopActions(navController, listOf("Dashboard" to Routes.ADMIN_DASH, "Support" to Routes.ADMIN_SUPPORT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
