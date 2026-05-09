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
fun ProductSetupScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Product Setup", "Add first products with images, prices and stock status") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Products", "0", Modifier.weight(1f)); DemoMetricCard("Ready", "No", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Cement", selected = true); Pill("Tools", selected = false); Pill("Plumbing", selected = false);  } }
            item { ActionCard("Add product", "Name, category, price, county, town and image URL.", "📦") { navController?.navigate(Routes.ADD_PRODUCT) } }
            item { ActionCard("Cloudinary images", "Product photos display from stored Cloudinary links.", "🖼") { navController?.navigate(Routes.ADD_PRODUCT) } }
            item { SimpleTopActions(navController, listOf("Add Product" to Routes.ADD_PRODUCT, "Product List" to Routes.PRODUCT_LIST)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
