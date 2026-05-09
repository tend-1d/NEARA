package com.salvah.neara.ui.screens.customer

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaGreen

@Composable
fun ProductDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Product Details", "Seller, price, image, stock and delivery") }
            item { ProfessionalCard(Modifier.padding(14.dp)) { Column(Modifier.padding(12.dp)) { AsyncImage(model = R.drawable.demo_cement, contentDescription = "Bamburi Cement", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxWidth().height(230.dp).clip(RoundedCornerShape(18.dp))); Spacer(Modifier.height(14.dp)); Text("Bamburi Cement 42.5N - 50kg", fontWeight = FontWeight.Bold, fontSize = 20.sp); Text("KES 750", color = NearaGreen, fontWeight = FontWeight.Bold, fontSize = 22.sp); Text("⭐ 4.6 (230 reviews)", color = Color(0xFF6B7280), fontSize = 12.sp); Spacer(Modifier.height(10.dp)); Row(verticalAlignment = Alignment.CenterVertically) { AsyncImage(model = R.drawable.demo_shop, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(42.dp).clip(RoundedCornerShape(12.dp))); Spacer(Modifier.width(10.dp)); Column(Modifier.weight(1f)) { Text("Kasarani Hardware", fontWeight = FontWeight.Bold); Text("Verified Supplier • Kasarani", fontSize = 12.sp, color = Color(0xFF6B7280)) }; StatusBadge("Chat") }; Spacer(Modifier.height(14.dp)); Text("Product Description", fontWeight = FontWeight.Bold); Text("High quality cement suitable for construction projects. Available for pickup or delivery through NEARA.", color = Color(0xFF6B7280), fontSize = 13.sp); Spacer(Modifier.height(18.dp)); Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { Box(Modifier.size(48.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFFE8F7ED)).clickable { navController?.navigate(Routes.CART) }, contentAlignment = Alignment.Center) { Text("🛒") }; GradientButton("Add to Cart", Modifier.weight(1f)) { navController?.navigate(Routes.CART) } } } } }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
