package com.zion.core.zion_servers

import android.util.Log
import com.zion.core.BASE_DEV_URL
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode

class ConnectionInitializer {
    // Pings a test_connection endpoint for a response. It works well for me since I am not touching
    // any of the vital endpoints.
    suspend fun establishConnection(): Int {
        // Sifa na utukufu ni kwa Jehovah! It returns 0 and works either way!
        return try {
            val response = client.get("$BASE_DEV_URL/test_connection")
            return if (response.status != HttpStatusCode.OK) -1 else 0
        } catch (e: Exception) {
            Log.e("SERVER_ERR", "${e.message}")
        }
    }
}