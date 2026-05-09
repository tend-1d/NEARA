package com.salvah.neara.services

import android.content.Context
import android.net.Uri
import android.os.Handler
import android.os.Looper
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

object CloudinaryService {
    const val CLOUD_NAME = "dmrgbtegg"

    // Create this as an unsigned upload preset in Cloudinary Dashboard > Settings > Upload.
    // Change this value to your actual preset name if different.
    const val UPLOAD_PRESET = "neara_unsigned"

    fun imageBaseUrl(publicId: String) = "https://res.cloudinary.com/$CLOUD_NAME/image/upload/$publicId"

    fun uploadImage(context: Context, uri: Uri, folder: String = "neara", onDone: (Boolean, String?) -> Unit) {
        try {
            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
            if (bytes == null) {
                onDone(false, "Unable to read selected image")
                return
            }
            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("upload_preset", UPLOAD_PRESET)
                .addFormDataPart("folder", folder)
                .addFormDataPart("file", "neara_upload.jpg", bytes.toRequestBody("image/*".toMediaTypeOrNull()))
                .build()

            val request = Request.Builder()
                .url("https://api.cloudinary.com/v1_1/$CLOUD_NAME/image/upload")
                .post(requestBody)
                .build()

            OkHttpClient().newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    Handler(Looper.getMainLooper()).post { onDone(false, e.message) }
                }
                override fun onResponse(call: Call, response: okhttp3.Response) {
                    val body = response.body?.string().orEmpty()
                    val url = if (response.isSuccessful) JSONObject(body).optString("secure_url") else ""
                    Handler(Looper.getMainLooper()).post {
                        if (url.isNotBlank()) onDone(true, url) else onDone(false, "Cloudinary upload failed. Check unsigned preset name.")
                    }
                }
            })
        } catch (e: Exception) {
            onDone(false, e.message)
        }
    }
}
