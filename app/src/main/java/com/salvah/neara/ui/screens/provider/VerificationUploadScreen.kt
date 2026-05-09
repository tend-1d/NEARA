package com.salvah.neara.ui.screens.provider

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
fun VerificationUploadScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Verification Upload", "Upload identity, work photos and business proof") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Step", "2/3", Modifier.weight(1f)); DemoMetricCard("Checks", "Pending", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("ID", selected = true); Pill("Work photos", selected = false); Pill("Location", selected = false);  } }
            item { ActionCard("Identity proof", "Upload national ID or business document when storage is active.", "🪪") { navController?.navigate(Routes.PROVIDER_BUSINESS) } }
            item { ActionCard("Portfolio", "Add past work photos to build customer trust.", "🖼") { navController?.navigate(Routes.PROVIDER_BUSINESS) } }
            item { SimpleTopActions(navController, listOf("Business Setup" to Routes.PROVIDER_BUSINESS, "Pending Screen" to Routes.VERIFICATION_PENDING)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
