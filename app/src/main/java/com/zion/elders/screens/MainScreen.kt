package com.zion.elders.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.zion.core.network.NetworkManager
import com.zion.core.network.NetworkMode
import com.zion.core.zion_servers.ConnectionInitializer
import com.zion.elders.components.backgroundColor
import com.zion.elders.components.common.BottomNavBar
import com.zion.elders.models.AppTab
import com.zion.elders.screens.meetings.MeetingsScreen
import kotlinx.coroutines.Dispatchers

@Composable
fun MainScreen(navController: NavHostController){
    var activeTab by remember { mutableStateOf(AppTab.HOME) }
    var error by remember { mutableStateOf("") }

    Scaffold(
        containerColor = backgroundColor,
        bottomBar = {
            BottomNavBar(currentTab = activeTab) { selectedTab ->
                activeTab = selectedTab
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {
            when(activeTab) {
                AppTab.HOME -> {
                    HomeScreen(navController = navController, onErrorOccurred = { error = it })
                }
                AppTab.MEETINGS -> {
                    MeetingsScreen(navController)
                }
                AppTab.PROJECTS -> {
                    ProjectsScreen()
                }
            }
        }
    }
}
