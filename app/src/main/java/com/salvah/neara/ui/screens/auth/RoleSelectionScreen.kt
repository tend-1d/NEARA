package com.salvah.neara.ui.screens.auth
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.ui.components.GradientButton
import com.salvah.neara.ui.components.HeaderBar
import com.salvah.neara.ui.theme.NearaLightBg
import com.salvah.neara.ui.navigation.Routes
@Composable fun RoleSelectionScreen(navController: NavController? = null){ Scaffold(containerColor=NearaLightBg){p-> Column(Modifier.fillMaxSize().padding(p)){ HeaderBar("Choose Your Space","Open the dashboard you want to use") ; Spacer(Modifier.height(40.dp)); GradientButton("Customer Dashboard",Modifier.fillMaxWidth().padding(20.dp)){navController?.navigate(Routes.CUSTOMER_HOME)}; GradientButton("Provider Dashboard",Modifier.fillMaxWidth().padding(20.dp)){navController?.navigate(Routes.PROVIDER_DASH)}; GradientButton("Supplier Dashboard",Modifier.fillMaxWidth().padding(20.dp)){navController?.navigate(Routes.PRODUCT_LIST)} } } }
