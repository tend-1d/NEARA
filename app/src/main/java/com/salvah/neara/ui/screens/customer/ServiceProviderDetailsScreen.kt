package com.salvah.neara.ui.screens.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
fun ServiceProviderDetailsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController, bottomBar = true) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Provider Profile", "Profile, rating, location and availability") }
            item { ProfessionalCard(Modifier.padding(14.dp)) { Column(Modifier.padding(12.dp)) { AsyncImage(model = R.drawable.plumber, contentDescription = "Provider", contentScale = ContentScale.Crop, modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(18.dp))); Spacer(Modifier.height(12.dp)); Text("John Plumbing Services", fontWeight = FontWeight.Bold, fontSize = 20.sp); Text("Plumbing Specialist • Online", color = NearaGreen, fontWeight = FontWeight.SemiBold); Spacer(Modifier.height(12.dp)); Row { DemoMetricCard("Jobs", "120", Modifier.weight(1f)); DemoMetricCard("Rating", "4.8", Modifier.weight(1f)); DemoMetricCard("Response", "15m", Modifier.weight(1f)) }; Text("About", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp)); Text("Professional plumbing services for homes and businesses. Shop/gallery images help customers verify quality before booking.", fontSize = 13.sp, color = androidx.compose.ui.graphics.Color(0xFF6B7280)); Spacer(Modifier.height(16.dp)); Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) { OutlinedButton(onClick = { navController?.navigate(Routes.MAP) }, modifier = Modifier.weight(1f)) { Text("Map") }; GradientButton("Book Now", Modifier.weight(1f)) { navController?.navigate(Routes.BOOK_SERVICE) } } } } }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
