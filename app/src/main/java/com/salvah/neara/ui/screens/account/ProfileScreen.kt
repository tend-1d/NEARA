package com.salvah.neara.ui.screens.account

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.models.NearaUser
import com.salvah.neara.services.CloudinaryService
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun ProfileScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val repo = remember { RealtimeRepository() }
    var user by remember { mutableStateOf(NearaUser()) }
    var fullName by remember { mutableStateOf("") }
    var town by remember { mutableStateOf("") }
    var county by remember { mutableStateOf("") }
    var uploading by remember { mutableStateOf(false) }
    var selectedImage by remember { mutableStateOf<Uri?>(null) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) selectedImage = uri
    }

    LaunchedEffect(Unit) {
        repo.getCurrentUser {
            user = it
            fullName = it.fullName
            town = it.town
            county = it.county
        }
    }

    fun saveProfile(profileImageUrl: String = user.profileImageUrl) {
        repo.updateCurrentUser(
            mapOf(
                "fullName" to fullName,
                "town" to town,
                "county" to county,
                "locationLabel" to "$town, $county",
                "profileImageUrl" to profileImageUrl
            )
        ) { ok, err ->
            Toast.makeText(context, if (ok) "Profile updated" else (err ?: "Update failed"), Toast.LENGTH_LONG).show()
        }
    }

    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Profile", "Manage account, location and profile picture") }
            item {
                ProfessionalCard(Modifier.padding(18.dp)) {
                    Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        AsyncImage(
                            model = selectedImage ?: user.profileImageUrl.ifBlank { R.drawable.placeholder_product },
                            contentDescription = "Profile image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(104.dp).clip(CircleShape)
                        )
                        Spacer(Modifier.height(12.dp))
                        GradientButton(if (uploading) "Uploading..." else "Choose Profile Picture", Modifier.fillMaxWidth()) {
                            imagePicker.launch("image/*")
                        }
                        Spacer(Modifier.height(12.dp))
                        NearaTextField(fullName, "Full name") { fullName = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(county, "County") { county = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(town, "Town / Estate") { town = it }
                        Spacer(Modifier.height(16.dp))
                        GradientButton("Save Profile", Modifier.fillMaxWidth()) {
                            val uri = selectedImage
                            if (uri != null) {
                                uploading = true
                                CloudinaryService.uploadImage(context, uri, "neara_profiles") { ok, urlOrErr ->
                                    uploading = false
                                    if (ok && !urlOrErr.isNullOrBlank()) saveProfile(urlOrErr)
                                    else Toast.makeText(context, urlOrErr ?: "Image upload failed", Toast.LENGTH_LONG).show()
                                }
                            } else saveProfile()
                        }
                    }
                }
            }
            item { Row(Modifier.fillMaxWidth().padding(horizontal = 10.dp)) { DemoMetricCard("Role", user.role.replaceFirstChar { it.uppercase() }, Modifier.weight(1f)); DemoMetricCard("Location", user.locationLabel.ifBlank { "$town, $county" }, Modifier.weight(1f)) } }
            item { ActionCard("Settings", "Open theme, reset password and logout controls.", "⚙") { navController?.navigate(Routes.SETTINGS) } }
            item { ActionCard("Order History", "View previous services, purchases and ratings.", "🧾") { navController?.navigate(Routes.HISTORY) } }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
