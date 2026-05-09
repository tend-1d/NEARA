package com.salvah.neara.ui.screens.auth

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.salvah.neara.R
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.SplashProgressBar
import com.salvah.neara.ui.navigation.Routes
import coil.compose.AsyncImage
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    LaunchedEffect(Unit) {
        delay(3000)
        val currentUser = FirebaseAuth.getInstance().currentUser
        if (currentUser != null) {
            repo.getCurrentUser { user ->
                navController?.navigate(Routes.dashboardForRole(user.role)) { popUpTo(Routes.SPLASH) { inclusive = true } }
            }
        } else {
            navController?.navigate(Routes.ONBOARDING) { popUpTo(Routes.SPLASH) { inclusive = true } }
        }
    }
    Box(Modifier.fillMaxSize().background(Color.Black)) {
        AsyncImage(
            model = R.drawable.neara_logo_dark,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Black.copy(.2f), Color.Black.copy(.75f)))))
        Column(Modifier.align(Alignment.BottomCenter).padding(30.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("NEARA", color = Color.White, fontWeight = FontWeight.Black, fontSize = 34.sp)
            Text("Everything near you, instantly.", color = Color.White.copy(.9f), fontSize = 14.sp)
            Spacer(Modifier.height(24.dp)); SplashProgressBar()
        }
    }
}
