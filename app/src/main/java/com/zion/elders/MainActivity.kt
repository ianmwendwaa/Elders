package com.zion.elders

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.zion.core.CommonEntities
import com.zion.core.network.NetworkManager
import com.zion.core.network.NetworkMode
import com.zion.core.repository.MembersRepository
import com.zion.core.zion_servers.ConnectionInitializer
import com.zion.elders.navigation.NavigationController
import com.zion.elders.ui.theme.EldersTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val entityLibrary = CommonEntities(this)

        lifecycleScope.launch {
            if (entityLibrary.getNetworkMode() == NetworkMode.OFFLINE) {
                Toast.makeText(this@MainActivity, "Could not establish a connection with Zion Servers! Opting for local functionalities", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this@MainActivity, "Successfully initialized a connection with Zion Servers!", Toast.LENGTH_LONG).show()
            }
        }

        setContent {
            EldersTheme {
                val navHostController = rememberNavController()
                NavigationController(navHostController)
            }
        }
    }
}