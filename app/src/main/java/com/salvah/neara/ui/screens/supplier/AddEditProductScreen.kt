package com.salvah.neara.ui.screens.supplier

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.salvah.neara.R
import com.salvah.neara.models.Product
import com.salvah.neara.services.CloudinaryService
import com.salvah.neara.services.RealtimeRepository
import com.salvah.neara.ui.components.*
import com.salvah.neara.ui.navigation.Routes
import com.salvah.neara.ui.theme.NearaLightBg

@Composable
fun AddEditProductScreen(navController: NavController? = null) {
    val context = LocalContext.current
    val repo = remember { RealtimeRepository() }
    var name by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Construction") }
    var price by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var sellerName by remember { mutableStateOf("") }
    var county by remember { mutableStateOf("Nairobi") }
    var town by remember { mutableStateOf("Kasarani") }
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    var uploading by remember { mutableStateOf(false) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) selectedImage = uri
    }

    fun saveProduct(imageUrl: String = "") {
        val amount = price.toDoubleOrNull() ?: 0.0
        val stockNumber = stock.toIntOrNull() ?: 0
        val product = Product(
            name = name.ifBlank { "New Product" },
            category = category.ifBlank { "General" },
            price = amount,
            county = county,
            town = town,
            sellerName = sellerName.ifBlank { "My Business" },
            imageUrl = imageUrl,
            description = description,
            stock = stockNumber,
            available = true
        )
        repo.saveProduct(product) { ok, err ->
            Toast.makeText(context, if (ok) "Product saved and visible to customers" else (err ?: "Save failed"), Toast.LENGTH_LONG).show()
            if (ok) navController?.navigate(Routes.PRODUCT_LIST)
        }
    }

    NearaPageScaffold(navController = navController) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            item { HeaderBar("Add / Edit Product", "Upload product photo directly from phone") }
            item { DashboardSettingsAction(navController) }
            item {
                ProfessionalCard(Modifier.padding(18.dp)) {
                    Column(Modifier.padding(18.dp)) {
                        AsyncImage(
                            model = selectedImage ?: R.drawable.placeholder_product,
                            contentDescription = "Product image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(20.dp))
                        )
                        Spacer(Modifier.height(12.dp))
                        GradientButton(if (uploading) "Uploading..." else "Choose Product Image", Modifier.fillMaxWidth()) {
                            imagePicker.launch("image/*")
                        }
                        Spacer(Modifier.height(14.dp))
                        NearaTextField(name, "Product name") { name = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(category, "Category") { category = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(price, "Price (KES)") { price = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(stock, "Stock quantity") { stock = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(sellerName, "Seller / business name") { sellerName = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(county, "County") { county = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(town, "Town / estate") { town = it }
                        Spacer(Modifier.height(10.dp))
                        NearaTextField(description, "Description") { description = it }
                        Spacer(Modifier.height(18.dp))
                        GradientButton("Save Product", Modifier.fillMaxWidth()) {
                            val uri = selectedImage
                            if (uri != null) {
                                uploading = true
                                CloudinaryService.uploadImage(context, uri, "neara_products") { ok, urlOrErr ->
                                    uploading = false
                                    if (ok && !urlOrErr.isNullOrBlank()) saveProduct(urlOrErr)
                                    else Toast.makeText(context, urlOrErr ?: "Image upload failed", Toast.LENGTH_LONG).show()
                                }
                            } else {
                                saveProduct()
                            }
                        }
                    }
                }
            }
            item { SimpleTopActions(navController, listOf("Products" to Routes.PRODUCT_LIST, "Orders" to Routes.ORDERS_RECEIVED)) }
            item { Spacer(Modifier.height(90.dp)) }
        }
    }
}
