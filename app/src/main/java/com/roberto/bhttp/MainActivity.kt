package com.roberto.bhttp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val statusText = TextView(this).apply {
            text = "Listo para probar BHTTP"
            textSize = 18f
            setPadding(40, 80, 40, 40)
        }

        val btnConectar = Button(this).apply {
            text = "Enviar petición BHTTP"
        }

        val layout = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            addView(statusText)
            addView(btnConectar)
        }

        setContentView(layout)

        btnConectar.setOnClickListener {
            statusText.text = "Conectando..."
            thread {
                val resultado = enviarPeticionBhttp("https://example.com")
                runOnUiThread {
                    statusText.text = resultado
                }
            }
        }
    }

    private fun enviarPeticionBhttp(url: String): String {
        return try {
            val client = OkHttpClient()
            val mediaType = "message/bhttp".toMediaType()
            val body = ByteArray(0).toRequestBody(mediaType)

            val request = Request.Builder()
                .url(url)
                .post(body)
                .build()

            client.newCall(request).execute().use { response ->
                "Respuesta del servidor: HTTP ${response.code}"
            }
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}
