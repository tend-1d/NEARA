package com.salvah.neara.ui.screens.onboarding

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.salvah.neara.R
import com.salvah.neara.ui.components.GradientButton
import com.salvah.neara.ui.navigation.Routes
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

private data class Slide(val image: Int, val title: String, val body: String)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(navController: NavController? = null) {
    val slides = listOf(
        Slide(R.drawable.onboarding_delivery_box, "Near you, always.", "A professional way to discover trusted services, products and local businesses around you."),
        Slide(R.drawable.onboarding_tracking_phone, "Everything near you, instantly.", "Track orders, suppliers and providers with a smarter location-first experience."),
        Slide(R.drawable.onboarding_billboard_highway, "Construction made easier.", "Find cement, tools, plumbing items and hardware suppliers in one place."),
        Slide(R.drawable.onboarding_car, "Move goods with confidence.", "Choose delivery options and follow progress from supplier to your location."),
        Slide(R.drawable.onboarding_kenya, "Built for Kenya. Built for trust.", "Use ratings and verified businesses to reduce regrets in new locations.")
    )
    val pager = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        HorizontalPager(state = pager) { page ->
            Box(Modifier.fillMaxSize()) {
                AsyncImage(
                    model = slides[page].image,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(.15f), Color.Black.copy(.82f)))))
                AnimatedVisibility(true, enter = fadeIn() + slideInVertically { it / 3 }, modifier = Modifier.align(Alignment.BottomStart).padding(26.dp)) {
                    Column {
                        Text(slides[page].title, color = Color.White, fontWeight = FontWeight.Black, fontSize = 30.sp, lineHeight = 34.sp)
                        Spacer(Modifier.height(10.dp))
                        Text(slides[page].body, color = Color.White.copy(.9f), fontSize = 15.sp, lineHeight = 21.sp)
                        Spacer(Modifier.height(22.dp))
                        Row {
                            repeat(slides.size) { i -> Box(Modifier.padding(4.dp).size(if (i == pager.currentPage) 28.dp else 9.dp, 9.dp).clip(CircleShape).background(if (i == pager.currentPage) Color(0xFF22D35E) else Color.White.copy(.45f))) }
                        }
                        Spacer(Modifier.height(18.dp))
                        GradientButton(if (pager.currentPage == slides.lastIndex) "Get Started" else "Next", Modifier.fillMaxWidth()) {
                            if (pager.currentPage == slides.lastIndex) navController?.navigate(Routes.LOGIN) { popUpTo(Routes.ONBOARDING) { inclusive = true } }
                            else scope.launch { pager.animateScrollToPage(pager.currentPage + 1) }
                        }
                    }
                }
            }
        }
    }
}
