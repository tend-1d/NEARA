package com.salvah.neara.ui.screens.auth
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.salvah.neara.ui.components.GradientButton
import com.salvah.neara.ui.components.HeaderBar
import com.salvah.neara.ui.components.ProfessionalCard
import com.salvah.neara.ui.theme.NearaLightBg
@Composable fun ForgotPasswordScreen(navController: NavController?=null){ val ctx=LocalContext.current; var email by remember{ mutableStateOf("")}; Scaffold(containerColor=NearaLightBg){p-> Column(Modifier.fillMaxSize().padding(p)){ HeaderBar("Reset Password","Enter your email to get reset instructions"); ProfessionalCard(Modifier.padding(20.dp)){ Column(Modifier.padding(20.dp)){ OutlinedTextField(email,{email=it}, label={Text("Email")}, modifier=Modifier.fillMaxWidth(), shape=RoundedCornerShape(16.dp)); Spacer(Modifier.height(20.dp)); GradientButton("Send reset link",Modifier.fillMaxWidth()){ FirebaseAuth.getInstance().sendPasswordResetEmail(email).addOnSuccessListener{Toast.makeText(ctx,"Reset email sent",Toast.LENGTH_SHORT).show(); navController?.popBackStack()}.addOnFailureListener{Toast.makeText(ctx,it.message,Toast.LENGTH_LONG).show()} } } } } } }
