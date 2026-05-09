package com.salvah.neara.ui.screens.account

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
fun DiscountsScreen(navController: NavController? = null) {
    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Discounts & Rewards", "Small rewards for valid app activity and ratings") }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Available", "KES 120", Modifier.weight(1f)); DemoMetricCard("Next", "2%", Modifier.weight(1f)) } }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) { Pill("Ratings", selected = true); Pill("Orders", selected = false); Pill("Referrals", selected = false);  } }
            item { ActionCard("Rating reward", "Complete an order and rate honestly to unlock small discounts.", "⭐") { navController?.navigate(Routes.REVIEW) } }
            item { ActionCard("Repeat purchase", "Frequent users receive controlled vouchers.", "🔁") { navController?.navigate(Routes.CUSTOMER_HOME) } }
            item { ActionCard("Referral voucher", "Invite customers and earn a small voucher after first order.", "🎁") {  } }
            item { SimpleTopActions(navController, listOf("Use Discount" to Routes.CUSTOMER_HOME, "Orders" to Routes.HISTORY)) }

            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
