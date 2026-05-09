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
fun AddEditServiceScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Add / Edit Service", "Create or update service details and pricing") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Mode", "Edit", Modifier.weight(1f)); DemoMetricCard("Visibility", "Active", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Name", selected = true); Pill("Price", selected = false); Pill("Area", selected = false);  } }
            item { ActionCard("Service name", "Example: Leak repair, haircut, wiring, cleaning.", "✍") {  } }
            item { ActionCard("Price estimate", "Set fixed price or call-out fee.", "💰") {  } }
            item { ActionCard("Photos", "Upload portfolio images later through Cloudinary.", "🖼") {  } }
            item { SimpleTopActions(navController, listOf("Save Service" to Routes.SERVICE_MANAGE, "Dashboard" to Routes.PROVIDER_DASH)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
