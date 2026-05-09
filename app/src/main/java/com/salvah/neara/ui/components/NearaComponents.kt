package com.salvah.neara.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.models.Product
import com.salvah.neara.models.ServiceItem
import com.salvah.neara.ui.theme.*

val NearaGradient = Brush.horizontalGradient(listOf(NearaGreen, NearaGreen2))


@Composable
fun assetForDemoImage(value: String, fallback: Int = R.drawable.placeholder_product): Any {
    return when (value.lowercase()) {
        "demo_cement", "cement" -> R.drawable.demo_cement
        "demo_drill", "drill" -> R.drawable.demo_drill
        "demo_pipes", "pipes" -> R.drawable.demo_pipes
        "demo_nails", "nails" -> R.drawable.demo_nails
        "demo_hammer", "hammer" -> R.drawable.demo_hammer
        "demo_shovel", "shovel", "jembe" -> R.drawable.demo_shovel
        "demo_shop", "shop", "hardware" -> R.drawable.demo_shop
        "demo_provider", "provider", "service" -> R.drawable.demo_provider
        "demo_plumber", "plumber" -> R.drawable.plumber
        else -> if (value.isBlank()) fallback else value
    }
}

@Composable
fun SoftBackground(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize()) {
        Box(Modifier.size(260.dp).offset(x = (-90).dp, y = 40.dp).graphicsLayer(alpha = 0.08f).clip(RoundedCornerShape(140.dp)).background(NearaGradient))
        Box(Modifier.size(220.dp).align(Alignment.TopEnd).offset(x = 80.dp, y = (-40).dp).graphicsLayer(alpha = 0.10f).clip(RoundedCornerShape(120.dp)).background(NearaGradient))
        Box(Modifier.size(180.dp).align(Alignment.BottomEnd).offset(x = 30.dp, y = 40.dp).graphicsLayer(alpha = 0.06f).clip(RoundedCornerShape(90.dp)).background(NearaGradient))
    }
}

@Composable
fun NearaPageScaffold(navController: androidx.navigation.NavController? = null, bottomBar: Boolean = false, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(containerColor = MaterialTheme.colorScheme.background, bottomBar = { if (bottomBar) NearaGreenBottomBar(navController) }) { padding ->
        Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) { SoftBackground(); content(padding) }
    }
}

@Composable
fun NearaLogoSmall(modifier: Modifier = Modifier) {
    AsyncImage(
        model = R.drawable.neara_logo_alt, // Change this to R.drawable.app_logo once you save the file
        contentDescription = "NEARA",
        contentScale = ContentScale.Crop,
        modifier = modifier.size(54.dp).clip(RoundedCornerShape(14.dp))
    )
}

@Composable
fun GradientButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (pressed) 0.96f else 1f, label = "btnScale")
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .height(46.dp)
            .scale(scale)
            .clip(RoundedCornerShape(14.dp))
            .background(NearaGradient)
            .clickable { pressed = true; onClick(); pressed = false }
    ) {
        Text(
            text = text,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            maxLines = 2,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
fun ProfessionalCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), border = BorderStroke(1.dp, Color(0x11000000)), content = content)
}

@Composable
fun HeaderBar(title: String, subtitle: String = "", showLogo: Boolean = true) {
    Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
        if (showLogo) NearaLogoSmall()
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFF111827))
            if (subtitle.isNotBlank()) Text(subtitle, color = Color(0xFF6B7280), fontSize = 13.sp)
        }
    }
}

@Composable
fun SplashProgressBar() {
    val progress = remember { Animatable(0f) }
    LaunchedEffect(Unit) { progress.animateTo(1f, animationSpec = tween(3000, easing = LinearEasing)) }
    Box(Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)).background(Color.White.copy(alpha = .16f))) {
        Box(Modifier.fillMaxWidth(progress.value).fillMaxHeight().background(NearaGradient))
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit = {}) {
    ProfessionalCard(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp).clickable(onClick = onClick)) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(model = assetForDemoImage(product.imageUrl), contentDescription = product.name, contentScale = ContentScale.Crop, modifier = Modifier.size(88.dp).clip(RoundedCornerShape(16.dp)))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(product.name, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, fontSize = 15.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(3.dp))
                Text("KES ${product.price.toInt()}", color = NearaGreen, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("${product.town}, ${product.county} • ${product.sellerName}", color = Color(0xFF6B7280), fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
fun ServiceCard(service: ServiceItem, onClick: () -> Unit = {}) {
    ProfessionalCard(modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp).clickable(onClick = onClick)) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(model = assetForDemoImage(service.imageUrl, R.drawable.demo_provider), contentDescription = service.name, contentScale = ContentScale.Crop, modifier = Modifier.size(72.dp).clip(RoundedCornerShape(16.dp)))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(service.providerName, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(service.name, color = Color(0xFF6B7280), fontSize = 12.sp)
                Text("⭐ ${service.rating} • ${service.town}, ${service.county}", color = NearaGreen, fontWeight = FontWeight.SemiBold, fontSize = 11.sp)
            }
            Box(Modifier.clip(RoundedCornerShape(12.dp)).background(NearaGradient).clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 8.dp)) { Text("Book", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp) }
        }
    }
}

@Composable
fun DemoMetricCard(title: String, value: String, modifier: Modifier = Modifier) {
    ProfessionalCard(modifier.padding(6.dp)) { Column(Modifier.padding(12.dp)) { Text(title, color = Color(0xFF6B7280), fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis); Text(value, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Bold, fontSize = 18.sp, maxLines = 1, overflow = TextOverflow.Ellipsis) } }
}

@Composable
fun Pill(text: String, modifier: Modifier = Modifier, selected: Boolean = false) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) NearaGradient else Brush.horizontalGradient(listOf(Color(0xFFF3F4F6), Color(0xFFF9FAFB))))
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) { Text(text, color = if (selected) Color.White else Color(0xFF374151), fontWeight = FontWeight.SemiBold, fontSize = 12.sp) }
}

@Composable
fun ActionCard(title: String, subtitle: String, emoji: String = "•", modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    ProfessionalCard(modifier.padding(8.dp).clickable(onClick = onClick)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(46.dp).clip(RoundedCornerShape(15.dp)).background(NearaGradient), contentAlignment = Alignment.Center) {
                Text(emoji, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Color(0xFF111827), fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(subtitle, color = Color(0xFF6B7280), fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = Color(0xFF6B7280), fontSize = 13.sp)
        Text(value, color = Color(0xFF111827), fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    }
}

@Composable
fun StatusBadge(text: String, color: Color = NearaGreen) {
    Box(Modifier.clip(RoundedCornerShape(50)).background(color.copy(alpha = .12f)).padding(horizontal = 12.dp, vertical = 6.dp)) {
        Text(text, color = color, fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}

@Composable
fun NearaTextField(value: String, label: String, modifier: Modifier = Modifier, onValueChange: (String) -> Unit = {}) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun SimpleTopActions(navController: androidx.navigation.NavController?, actions: List<Pair<String, String>>) {
    Column(Modifier.padding(horizontal = 10.dp)) {
        actions.chunked(2).forEach { row ->
            Row(Modifier.fillMaxWidth()) {
                row.forEach { (label, route) ->
                    ActionCard(label, "Open $label", "›", Modifier.weight(1f)) { navController?.navigate(route) }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}


@Composable
fun DashboardSettingsAction(navController: androidx.navigation.NavController?) {
    ActionCard("Settings", "Edit profile, theme and logout.", "⚙", Modifier.padding(horizontal = 10.dp)) {
        navController?.navigate(com.salvah.neara.ui.navigation.Routes.SETTINGS)
    }
}


@Composable
fun NearaGreenBottomBar(navController: androidx.navigation.NavController?) {
    val items = listOf(Triple("⌂", "Home", com.salvah.neara.ui.navigation.Routes.CUSTOMER_HOME), Triple("▤", "Orders", com.salvah.neara.ui.navigation.Routes.HISTORY), Triple("⌖", "Map", com.salvah.neara.ui.navigation.Routes.MAP), Triple("●", "Profile", com.salvah.neara.ui.navigation.Routes.PROFILE))
    NavigationBar(containerColor = NearaGreen, tonalElevation = 8.dp) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(selected = index == 0, onClick = { navController?.navigate(item.third) }, icon = { Column(horizontalAlignment = Alignment.CenterHorizontally) { Text(item.first, color = Color.White, fontSize = 17.sp, textAlign = TextAlign.Center); Text(item.second, color = Color.White, fontSize = 10.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center) } }, label = null, colors = NavigationBarItemDefaults.colors(indicatorColor = Color.White.copy(alpha = 0.18f), selectedIconColor = Color.White, unselectedIconColor = Color.White.copy(alpha = 0.82f)))
        }
    }
}
