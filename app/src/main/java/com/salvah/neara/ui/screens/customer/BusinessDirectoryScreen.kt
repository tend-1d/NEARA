package com.salvah.neara.ui.screens.customer

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.models.Business
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaGreen

@Composable
fun BusinessDirectoryScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    var businesses by remember { mutableStateOf<List<Business>>(emptyList()) }
    LaunchedEffect(Unit) { repo.loadBusinesses { businesses = it } }
    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Business Directory", "Verified local businesses and suppliers") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Verified", businesses.count{it.verified}.toString(), Modifier.weight(1f)); DemoMetricCard("Near you", businesses.size.toString(), Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Suppliers", selected = true); Pill("Providers"); Pill("Top rated") } }
            items(businesses.size) { idx ->
                val b = businesses[idx]
                ProfessionalCard(Modifier.padding(horizontal = 14.dp, vertical = 6.dp).clickable { navController?.navigate(if (b.type == "supplier") Routes.PRODUCT_DETAILS else Routes.SERVICE_DETAILS) }) {
                    Row(Modifier.padding(10.dp)) {
                        AsyncImage(model = assetForDemoImage(b.imageUrl, R.drawable.demo_shop), contentDescription = b.name, contentScale = ContentScale.Crop, modifier = Modifier.size(76.dp).clip(RoundedCornerShape(16.dp)))
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(b.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("${b.category} • ${b.town}, ${b.county}", color = androidx.compose.ui.graphics.Color(0xFF6B7280), fontSize = 12.sp)
                            Text("⭐ ${b.rating} • ${if (b.online) "Online" else "Offline"}", color = NearaGreen, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Text("›", fontSize = 24.sp)
                    }
                }
            }
            item { SimpleTopActions(navController, listOf("Search" to Routes.SEARCH, "Map" to Routes.MAP)) }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
