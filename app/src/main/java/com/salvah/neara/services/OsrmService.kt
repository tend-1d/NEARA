package com.salvah.neara.services

import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class OsrmService {
    private val client = OkHttpClient()
    fun routeUrl(fromLon: Double, fromLat: Double, toLon: Double, toLat: Double): String =
        "https://router.project-osrm.org/route/v1/driving/$fromLon,$fromLat;$toLon,$toLat?overview=full&geometries=geojson"

    fun fetchDistanceEta(fromLon: Double, fromLat: Double, toLon: Double, toLat: Double, onResult: (String, String) -> Unit) {
        Thread {
            try {
                val body = client.newCall(Request.Builder().url(routeUrl(fromLon, fromLat, toLon, toLat)).build()).execute().body?.string().orEmpty()
                val route = JSONObject(body).getJSONArray("routes").getJSONObject(0)
                val km = route.getDouble("distance") / 1000.0
                val min = route.getDouble("duration") / 60.0
                onResult("%.1f km".format(km), "%.0f min".format(min))
            } catch (e: Exception) { onResult("Demo route", "ETA unavailable") }
        }.start()
    }
}
