package com.salvah.neara.ui.screens.auth

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.salvah.neara.services.AuthService
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.GradientButton
import com.salvah.neara.ui.components.HeaderBar
import com.salvah.neara.ui.components.NearaPageScaffold
import com.salvah.neara.ui.components.ProfessionalCard
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun LoginScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val authService = remember { AuthService(context) }
    val repo = remember { RealtimeRepository() }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var busy by remember { mutableStateOf(false) }

    fun openRoleDashboard() {
        repo.getCurrentUser { user ->
            busy = false
            navController?.navigate(Routes.dashboardForRole(user.role)) { popUpTo(Routes.LOGIN) { inclusive = true } }
        }
    }

    val googleLauncher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val account = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        val token = try { account.result.idToken } catch (_: Exception) { null }
        if (token.isNullOrBlank()) {
            busy = false
            Toast.makeText(context, "Google login failed. Add Firebase Web Client ID.", Toast.LENGTH_LONG).show()
        } else {
            authService.signInWithGoogleIdToken(token) { ok, err ->
                if (ok) openRoleDashboard() else {
                    busy = false
                    Toast.makeText(context, err ?: "Google login failed", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    NearaPageScaffold(navController = navController) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(MaterialTheme.colorScheme.background), horizontalAlignment = Alignment.CenterHorizontally) {
            HeaderBar("Welcome Back", "Login to continue with NEARA")
            Spacer(Modifier.weight(1f))
            ProfessionalCard(Modifier.padding(20.dp)) {
                Column(Modifier.padding(20.dp)) {
                    OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(password, { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp))
                    Spacer(Modifier.height(18.dp))
                    GradientButton(if (busy) "Logging in..." else "Login", Modifier.fillMaxWidth()) {
                        if (email.isBlank() || password.isBlank()) Toast.makeText(context,"Enter email and password",Toast.LENGTH_SHORT).show()
                        else {
                            busy = true
                            authService.loginEmail(email, password) { ok, err ->
                                if (ok) openRoleDashboard() else {
                                    busy = false
                                    Toast.makeText(context, err ?: "Invalid email or password", Toast.LENGTH_LONG).show()
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(onClick = {
                        val intent = authService.googleSignInIntent()
                        if (intent == null) Toast.makeText(context,"Google login unavailable",Toast.LENGTH_LONG).show()
                        else { busy = true; googleLauncher.launch(intent) }
                    }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) { Text("Continue with Google") }
                    TextButton(onClick = { navController?.navigate(Routes.REGISTER) }) { Text("Create account") }
                    TextButton(onClick = { navController?.navigate(Routes.FORGOT) }) { Text("Forgot password?") }
                }
            }
            Spacer(Modifier.weight(1f))
        }
    }
}
