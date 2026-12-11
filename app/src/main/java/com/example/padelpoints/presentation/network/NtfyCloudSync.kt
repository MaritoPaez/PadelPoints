package com.example.padelpoints.presentation.network

import android.util.Log
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class NtfyCloudSync {

    var courtPin: String = "1234"

    fun syncStateToCloudAsync(jsonState: String) {
        val pin = courtPin.trim()
        if (pin.isBlank()) return

        Thread {
            try {
                val url = URL("https://ntfy.sh/padelpoints_court_$pin")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "POST"
                conn.setRequestProperty("Content-Type", "application/json")
                conn.connectTimeout = 2000
                conn.readTimeout = 2000
                conn.doOutput = true

                val writer = OutputStreamWriter(conn.outputStream)
                writer.write(jsonState)
                writer.flush()

                val responseCode = conn.responseCode
                conn.disconnect()
                Log.d("NtfyCloudSync", "Punto enviado a la nube ntfy.sh ($responseCode)")
            } catch (e: Exception) {
                Log.e("NtfyCloudSync", "Error enviando a ntfy.sh", e)
            }
        }.start()
    }
}
