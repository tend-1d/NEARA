package com.salvah.neara.ui.screens.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.models.Order
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderHistoryScreen(navController: NavController? = null) {
    val repo = remember { RealtimeRepository() }
    var orders by remember { mutableStateOf<List<Order>>(emptyList()) }
    var selectedMonth by remember { mutableStateOf("All Months") }
    var monthOpen by remember { mutableStateOf(false) }
    val months = listOf("All Months", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December")
    LaunchedEffect(Unit) { repo.loadOrdersForCurrentUser { orders = it } }

    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Order History", "View purchases and bookings by selected month") }
            item { DashboardSettingsAction(navController) }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Completed", orders.count { it.status.equals("completed", true) }.toString(), Modifier.weight(1f)); DemoMetricCard("Pending", orders.count { it.status.equals("pending", true) }.toString(), Modifier.weight(1f)) } }
            item {
                ExposedDropdownMenuBox(
                    expanded = monthOpen,
                    onExpandedChange = { monthOpen = !monthOpen },
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                ) {
                    OutlinedTextField(
                        value = selectedMonth,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Select month") },
                        modifier = Modifier.fillMaxWidth().menuAnchor()
                    )
                    ExposedDropdownMenu(expanded = monthOpen, onDismissRequest = { monthOpen = false }) {
                        months.forEach { month -> DropdownMenuItem(text = { Text(month) }, onClick = { selectedMonth = month; monthOpen = false }) }
                    }
                }
            }
            if (orders.isEmpty()) {
                item { ActionCard("No orders yet", "Completed purchases and bookings will appear here.", "🧾") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            } else {
                items(orders) { order ->
                    ActionCard(order.itemName, "${order.status} • KES ${order.amount.toInt()}", "🧾") { navController?.navigate(Routes.ORDER_DETAILS) }
                    if (order.status.equals("completed", true) && !order.ratingSubmitted) {
                        ActionCard("Rate this business", "Help trusted businesses stand out in the industry.", "⭐") { navController?.navigate(Routes.REVIEW) }
                    }
                }
            }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
