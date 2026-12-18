package com.zion.elders.members_ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zion.elders.R

@Composable
fun MainScreen(){
    var currentScreen by remember { mutableStateOf(ClientScreens.HOME) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            ClientBottomNavBar(currentScreen) { selectedScreen ->
                currentScreen = selectedScreen
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.padding(innerPadding)
                .fillMaxSize()
        ){
            when(currentScreen){
                ClientScreens.HOME -> {

                }
                ClientScreens.PROFILE -> {

                }
            }
        }
    }
}

enum class ClientScreens(
    val label: String,
    val filledIcon: Int,
    val outlinedIcon: Int
){
    HOME("Home", R.drawable.home_filled, R.drawable.home_outline),
    PROFILE("Profile", R.drawable.group_filled, R.drawable.group_outline)
}
@Composable
fun ClientBottomNavBar(
    currentScreen: ClientScreens,
    onCurrentScreenChanged: (ClientScreens)-> Unit
){
    val deepEmerald = Color(0xFF00674F)
    val warmSand = Color(0xFFEFE6DC)
    val espressoText = Color(0xFF3B2618)
    val mutedBrown = Color(0xFF6E472B)

    NavigationBar(
        containerColor = warmSand,
        modifier = Modifier.height(48.dp)
    ) {
        ClientScreens.entries.forEach { navItem ->
            val isSelected = (currentScreen == navItem)

            NavigationBarItem(
                selected = isSelected,
                onClick = { onCurrentScreenChanged(navItem)},
                icon = {
                    Icon(
                        painter = painterResource(if (isSelected) navItem.filledIcon else navItem.outlinedIcon),
                        contentDescription = "nav_item_img")
                },
                label = {
                    Text(
                        text = navItem.label,
                        fontSize = 14.sp,
                        color = Color.Black,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    indicatorColor = deepEmerald,
                    selectedTextColor = deepEmerald,
                    unselectedIconColor = mutedBrown,
                    unselectedTextColor = espressoText.copy(alpha = 0.75f)
                )
            )
        }
    }
}