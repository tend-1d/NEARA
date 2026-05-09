package com.salvah.neara.ui.screens.supplier

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.models.Product
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun ProductListScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    var products by remember { mutableStateOf<List<Product>>(emptyList()) }
    LaunchedEffect(Unit) { repo.loadProducts { products = it } }

    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Supplier Dashboard", "Manage inventory, product images, orders and sales") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Listed", products.size.toString(), Modifier.weight(1f)); DemoMetricCard("In stock", products.count { it.available }.toString(), Modifier.weight(1f)) } }
            item { ActionCard("Add Product", "Upload image, price, stock and make it visible to customers.", "➕") { navController?.navigate(Routes.ADD_PRODUCT) } }
            item { ActionCard("Orders Received", "Open real-time customer product orders.", "📦") { navController?.navigate(Routes.ORDERS_RECEIVED) } }
            item { SectionTitleLocal("Inventory") }
            items(products) { product ->
                ProductCard(product) { navController?.navigate(Routes.ADD_PRODUCT) }
            }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}

@Composable private fun SectionTitleLocal(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(18.dp, 18.dp, 18.dp, 4.dp))
}
