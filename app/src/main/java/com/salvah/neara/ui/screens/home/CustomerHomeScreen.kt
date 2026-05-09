package com.salvah.neara.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.models.Product
import com.salvah.neara.models.ServiceItem
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun CustomerHomeScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    var query by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("Loading location...") }
    var products by remember { mutableStateOf<List<Product>>(emptyList()) }
    var services by remember { mutableStateOf<List<ServiceItem>>(emptyList()) }

    LaunchedEffect(Unit) {
        repo.seedSampleData()
        repo.getCurrentUser { location = it.locationLabel }
        repo.loadProducts { products = it }
        repo.loadServices { services = it }
    }

    val filteredProducts = products.filter { it.available && (query.isBlank() || it.name.contains(query, true) || it.category.contains(query,true) || it.sellerName.contains(query,true)) }
    val filteredServices = services.filter { it.available && (query.isBlank() || it.name.contains(query, true) || it.category.contains(query,true) || it.providerName.contains(query,true)) }

    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding).background(MaterialTheme.colorScheme.background)) {
            item { HeaderBar("Find everything", location) }
            item { ProfessionalCard(Modifier.padding(horizontal = 14.dp, vertical = 6.dp)) { Row(Modifier.padding(12.dp)) { Column(Modifier.weight(1f)) { Text("Find the best services & products near you", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, fontSize = 17.sp, color = MaterialTheme.colorScheme.onSurface); Spacer(Modifier.height(8.dp)); Box(Modifier.clip(RoundedCornerShape(12.dp)).background(NearaGradient).clickable { navController?.navigate(Routes.SEARCH) }.padding(horizontal = 14.dp, vertical = 8.dp)) { Text("Explore", color = androidx.compose.ui.graphics.Color.White, fontSize = 12.sp, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) } }; AsyncImage(model = R.drawable.demo_shop, contentDescription = null, contentScale = androidx.compose.ui.layout.ContentScale.Crop, modifier = Modifier.size(96.dp).clip(RoundedCornerShape(16.dp))) } } }
            item { DashboardSettingsAction(navController) }
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Search products, services, businesses...") },
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp)
                )
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp)) {
                    ProfessionalCard(Modifier.weight(1f).padding(6.dp).clickable { navController?.navigate(Routes.RESULTS) }) {
                        Column(Modifier.padding(16.dp)) { Text("Products", color = androidx.compose.ui.graphics.Color.Gray); Text(filteredProducts.size.toString(), style = MaterialTheme.typography.headlineMedium) }
                    }
                    ProfessionalCard(Modifier.weight(1f).padding(6.dp).clickable { navController?.navigate(Routes.SEARCH) }) {
                        Column(Modifier.padding(16.dp)) { Text("Services", color = androidx.compose.ui.graphics.Color.Gray); Text(filteredServices.size.toString(), style = MaterialTheme.typography.headlineMedium) }
                    }
                }
            }
            item { SectionTitle("Products near you") }
            items(filteredProducts) { ProductCard(it) { navController?.navigate(Routes.PRODUCT_DETAILS) } }
            item { SectionTitle("Services near you") }
            items(filteredServices) { ServiceCard(it) { navController?.navigate(Routes.SERVICE_DETAILS) } }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable fun SectionTitle(text: String) { Text(text, style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(18.dp, 18.dp, 18.dp, 4.dp)) }

@Composable
fun NearaBottomBar(navController: NavController?) { NearaGreenBottomBar(navController) }
