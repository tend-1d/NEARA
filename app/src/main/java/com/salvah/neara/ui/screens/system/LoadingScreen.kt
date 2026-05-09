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
fun LoadingScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Loading", "Preparing NEARA experience") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", "Please wait", Modifier.weight(1f)); Spacer(Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Secure", selected = true); Pill("Fast", selected = false); Pill("Ready", selected = false);  } }
            item { ActionCard("Preparing screen", "Loading app resources and user state.", "⏳") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { SimpleTopActions(navController, listOf("Home" to Routes.CUSTOMER_HOME)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
