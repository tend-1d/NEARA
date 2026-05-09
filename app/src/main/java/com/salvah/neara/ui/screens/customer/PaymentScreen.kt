package com.salvah.neara.ui.screens.customer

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
fun PaymentScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Payment", "Review amount and choose payment method") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Amount", "KES 8,460", Modifier.weight(1f)); DemoMetricCard("Method", "M-Pesa", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("M-Pesa", selected = true); Pill("Cash later", selected = false); Pill("Wallet", selected = false);  } }
            item { ActionCard("M-Pesa STK Push", "Payment integration structure is ready for Daraja credentials.", "💳") { navController?.navigate(Routes.PAYMENT_PROCESSING) } }
            item { ActionCard("Transaction record", "Every successful payment is stored for history and admin reports.", "🧾") { navController?.navigate(Routes.TRANSACTION_FILTER) } }
            item { SimpleTopActions(navController, listOf("Process Payment" to Routes.PAYMENT_PROCESSING, "Order Summary" to Routes.ORDER_SUMMARY)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
