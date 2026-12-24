package com.zion.core.network

import android.util.Log
import com.zion.core.zion_servers.ConnectionInitializer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

class NetworkManager(private val connectionInitializer: ConnectionInitializer) {
    private val _mode = MutableStateFlow(NetworkMode.OFFLINE)
    val mode = _mode.asStateFlow()

    suspend fun initialize(): NetworkMode = withContext(Dispatchers.IO) {
        val connectionStatus = try {
            connectionInitializer.establishConnection()
        } catch (e: Exception) {
            Log.e("NETWORK_MANAGER_ERR", "${e.message}")
            -1
        }

        val resolvedMode = if (connectionStatus != 0) NetworkMode.OFFLINE else NetworkMode.ONLINE
        _mode.value = resolvedMode
        resolvedMode
    }
}