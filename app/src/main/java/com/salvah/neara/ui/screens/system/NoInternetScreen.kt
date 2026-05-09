package com.salvah.neara.ui.screens.system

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
fun NoInternetScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("No Internet", "Connect to the internet to load live data") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Connection", "Offline", Modifier.weight(1f)); Spacer(Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Wi-Fi", selected = true); Pill("Mobile data", selected = false);  } }
            item { ActionCard("Reconnect", "Turn on internet then retry.", "📶") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { ActionCard("Cached mode", "Previously loaded demo items may still appear.", "💾") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { SimpleTopActions(navController, listOf("Retry" to Routes.CUSTOMER_HOME, "Support" to Routes.SUPPORT)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
