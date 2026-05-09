package com.salvah.neara.ui.screens.customer

import android.os.Bundle
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salvah.neara.services.OsrmService
import com.salvah.neara.ui.components.HeaderBar
import com.salvah.neara.ui.components.NearaPageScaffold
import com.salvah.neara.ui.components.ProfessionalCard
import com.salvah.neara.ui.theme.NearaLightBg
import org.maplibre.android.MapLibre
import org.maplibre.android.camera.CameraPosition
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView
import org.maplibre.android.maps.Style

@Composable
fun MapTrackingScreen(navController: NavController? = null) {
    val context = LocalContext.current
    var distance by remember { mutableStateOf("Calculating...") }
    var eta by remember { mutableStateOf("Calculating...") }
    LaunchedEffect(Unit) {
        OsrmService().fetchDistanceEta(36.8219, -1.2921, 36.8967, -1.2183) { d, e ->
            distance = d
            eta = e
        }
    }
    NearaPageScaffold(navController = navController) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            HeaderBar("Delivery Tracking", "MapLibre + OSRM demo route")
            AndroidView(
                factory = {
                    MapLibre.getInstance(context)
                    MapView(context).apply {
                        onCreate(Bundle())
                        getMapAsync { map ->
                            val styleJson = """{
                                "version": 8,
                                "sources": {
                                    "osm": {
                                        "type": "raster",
                                        "tiles": ["https://tile.openstreetmap.org/{z}/{x}/{y}.png"],
                                        "tileSize": 256
                                    }
                                },
                                "layers": [{
                                    "id": "osm",
                                    "type": "raster",
                                    "source": "osm"
                                }]
                            }""".trimIndent()
                            map.setStyle(Style.Builder().fromJson(styleJson))
                            map.cameraPosition = CameraPosition.Builder()
                                .target(LatLng(-1.2921, 36.8219))
                                .zoom(11.0)
                                .build()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().weight(1f)
            )
            ProfessionalCard(Modifier.padding(18.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Route Distance: $distance")
                    Text("Estimated Time: $eta")
                    Text("Supplier: Kasarani Hardware → Customer")
                }
            }
        }
    }
}
