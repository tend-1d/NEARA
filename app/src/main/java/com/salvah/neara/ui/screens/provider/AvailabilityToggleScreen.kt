package com.salvah.neara.ui.screens.provider

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun AvailabilityToggleScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val repo = remember { RealtimeRepository() }
    var online by remember { mutableStateOf(true) }
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Availability", "Choose when you appear in nearby customer searches") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Status", if (online) "Online" else "Offline", Modifier.weight(1f)); DemoMetricCard("Visibility", if (online) "Customers can find you" else "Hidden", Modifier.weight(1f)) } }
            item {
                ProfessionalCard(Modifier.padding(18.dp)) {
                    Row(Modifier.fillMaxWidth().padding(18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(Modifier.weight(1f)) {
                            Text("Provider availability", style = MaterialTheme.typography.titleMedium)
                            Text(if (online) "You are visible to customers." else "You are offline and hidden from search.", style = MaterialTheme.typography.bodySmall)
                        }
                        Switch(
                            checked = online,
                            onCheckedChange = {
                                online = it
                                repo.setCurrentProviderOnline(it) { ok, err ->
                                    Toast.makeText(context, if (ok) "Availability updated" else (err ?: "Update failed"), Toast.LENGTH_SHORT).show()
                                }
                            },
                            colors = SwitchDefaults.colors(uncheckedThumbColor = Color.Red, uncheckedTrackColor = Color.Red.copy(alpha = .25f))
                        )
                    }
                }
            }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Online", selected = online); Pill("Offline", selected = !online); } }
            item { SimpleTopActions(navController, listOf("Dashboard" to Routes.PROVIDER_DASH, "Requests" to Routes.INCOMING)) }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
