package com.salvah.neara.ui.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.models.*
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun AdminDashboardScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    var users by remember { mutableStateOf<List<NearaUser>>(emptyList()) }
    var products by remember { mutableStateOf<List<Product>>(emptyList()) }
    var services by remember { mutableStateOf<List<ServiceItem>>(emptyList()) }
    var businesses by remember { mutableStateOf<List<Business>>(emptyList()) }
    var orders by remember { mutableStateOf<List<Order>>(emptyList()) }
    LaunchedEffect(Unit) {
        repo.loadUsers { users = it }
        repo.loadProducts { products = it }
        repo.loadServices { services = it }
        repo.loadBusinesses { businesses = it }
        repo.loadAllOrders { orders = it }
    }

    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Admin Dashboard", "Live reports, approvals, analytics and monitoring") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Users", users.size.toString(), Modifier.weight(1f)); DemoMetricCard("Orders", orders.size.toString(), Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Businesses", businesses.size.toString(), Modifier.weight(1f)); DemoMetricCard("Products", products.size.toString(), Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Services", services.size.toString(), Modifier.weight(1f)); DemoMetricCard("Pending", businesses.count { it.approvalStatus == "pending" }.toString(), Modifier.weight(1f)) } }
            item { ActionCard("User management", "View customers, providers and suppliers from app data.", "👥") { navController?.navigate(Routes.ADMIN_USERS) } }
            item { ActionCard("Approvals", "Review provider and supplier businesses awaiting approval.", "✅") { navController?.navigate(Routes.ADMIN_PROVIDER_APPROVALS) } }
            item { ActionCard("Analytics", "Most searched services, products and missing demand reports.", "📊") { navController?.navigate(Routes.ADMIN_ANALYTICS) } }
            item { ActionCard("Order monitoring", "Track live orders, bookings, statuses and complaints.", "📦") { navController?.navigate(Routes.ADMIN_ORDERS) } }
            item { SimpleTopActions(navController, listOf("Payments" to Routes.ADMIN_PAYMENTS, "Support" to Routes.ADMIN_SUPPORT, "Suggestions" to Routes.ADMIN_SUGGESTIONS)) }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
