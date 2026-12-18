package com.zion.core.zion_servers

import android.util.Log
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode

class ConnectionInitAPI {
    suspend fun establishConnection(): Int {
        // Sifa na utukufu ni kwa Jehovah! It returns 0!!
        return try {
            val response = client.get("http://192.168.8.104:8080/test_connection")
            return if (response.status != HttpStatusCode.OK) -1 else 0
        }catch (e: Exception) {
            Log.e("SERVER_ERR", "${e.message}")
        }
    }
}