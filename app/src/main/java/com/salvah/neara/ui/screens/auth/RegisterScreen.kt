package com.salvah.neara.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.services.AuthService
import com.salvah.neara.ui.components.GradientButton
import com.salvah.neara.ui.components.HeaderBar
import com.salvah.neara.ui.components.NearaPageScaffold
import com.salvah.neara.ui.components.ProfessionalCard
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg
import com.salvah.neara.utils.kenyaCounties

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(navController: NavController? = null) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }; var email by remember { mutableStateOf("") }; var password by remember { mutableStateOf("") }; var town by remember { mutableStateOf("") }; var role by remember { mutableStateOf("customer") }
    var county by remember { mutableStateOf("Nairobi") }; var countyOpen by remember { mutableStateOf(false) }; var roleOpen by remember { mutableStateOf(false) }; var busy by remember { mutableStateOf(false) }
    NearaPageScaffold(navController = navController) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(MaterialTheme.colorScheme.background).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            HeaderBar("Create Account", "Join NEARA and find everything near you")
            ProfessionalCard(Modifier.padding(20.dp)) {
                Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    OutlinedTextField(name,{name=it},label={Text("Full name")},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(10.dp)); OutlinedTextField(email,{email=it},label={Text("Email")},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(10.dp)); OutlinedTextField(password,{password=it},label={Text("Password")},visualTransformation=PasswordVisualTransformation(),modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(10.dp)); ExposedDropdownMenuBox(expanded = countyOpen, onExpandedChange = { countyOpen = !countyOpen }) { OutlinedTextField(county,{},readOnly=true,label={Text("County")},modifier=Modifier.fillMaxWidth().menuAnchor(),shape=RoundedCornerShape(16.dp)); ExposedDropdownMenu(countyOpen,{countyOpen=false}) { kenyaCounties.forEach { DropdownMenuItem(text={Text(it)}, onClick={county=it;countyOpen=false}) } } }
                    Spacer(Modifier.height(10.dp)); OutlinedTextField(town,{town=it},label={Text("Town / Estate")},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(10.dp)); ExposedDropdownMenuBox(expanded = roleOpen, onExpandedChange = { roleOpen = !roleOpen }) { OutlinedTextField(role,{},readOnly=true,label={Text("Role")},modifier=Modifier.fillMaxWidth().menuAnchor(),shape=RoundedCornerShape(16.dp)); ExposedDropdownMenu(roleOpen,{roleOpen=false}) { listOf("customer","provider","supplier").forEach { DropdownMenuItem(text={Text(it)}, onClick={role=it;roleOpen=false}) } } }
                    Spacer(Modifier.height(18.dp)); GradientButton(if (busy) "Creating..." else "Create Account", Modifier.fillMaxWidth()) {
                        when {
                            name.isBlank() || email.isBlank() || town.isBlank() -> Toast.makeText(context, "Fill all required fields", Toast.LENGTH_SHORT).show()
                            password.length < 6 -> Toast.makeText(context, "Password should be at least 6 characters", Toast.LENGTH_SHORT).show()
                            else -> {
                                busy=true
                                AuthService(context).registerEmail(name,email,password,county,town,role){ok,err->
                                    busy=false
                                    if(ok) navController?.navigate(Routes.dashboardForRole(role)) { popUpTo(Routes.REGISTER) { inclusive = true } }
                                    else Toast.makeText(context,err?:"Registration failed",Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    }
                    TextButton(onClick={navController?.navigate(Routes.LOGIN)}) { Text("Already have an account? Login") }
                }
            }
        }
    }
}
