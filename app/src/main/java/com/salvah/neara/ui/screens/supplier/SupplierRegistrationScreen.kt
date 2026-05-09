package com.salvah.neara.ui.screens.supplier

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
fun SupplierRegistrationScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Supplier Registration", "Register hardware, shop or construction material business") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Step", "1/2", Modifier.weight(1f)); DemoMetricCard("Type", "Supplier", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Hardware", selected = true); Pill("Materials", selected = false); Pill("Tools", selected = false);  } }
            item { ActionCard("Business information", "Shop name, county, town and product category.", "🏪") { navController?.navigate(Routes.PRODUCT_SETUP) } }
            item { ActionCard("Location identity", "Customers will find you by nearby search and map.", "📍") { navController?.navigate(Routes.PRODUCT_SETUP) } }
            item { SimpleTopActions(navController, listOf("Product Setup" to Routes.PRODUCT_SETUP, "Product List" to Routes.PRODUCT_LIST)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
