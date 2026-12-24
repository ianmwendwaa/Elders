// Created on 24/12/2026
//
// Working even on Christmas Eve to get that build of the year. The ui design was transcribed by me

package com.zion.elders.screens.members

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zion.elders.R
import com.zion.elders.components.common.ImageButton
import com.zion.elders.components.pillBackgroundColor
import com.zion.elders.ui.theme.cardTitle
import com.zion.elders.ui.theme.experimentalBackground

@Composable
fun ViewMembersScreen() {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
    ) {
        // Top card
        TopCard()

        // Filter buttons
        FilterButtons()


    }
}

@Composable
fun TopCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardTitle
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(10.dp)
        ) {
            Text(text = "Active group directory", fontSize = 14.sp, color = experimentalBackground)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                // Active members text
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "10", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
                    Text(text = "Active Members (0 officials)", fontSize = 15.sp, color = Color.White)
                }
                ImageButton(
                    buttonLabel = "Add Member",
                    imgRes = R.drawable.group_filled,
                    onClicked = {  }
                )
            }
            TextField(
                value = "",
                onValueChange = { },
                modifier = Modifier.fillMaxWidth().height(65.dp),
                leadingIcon = { Icon(painterResource(R.drawable.search), contentDescription = null, tint = Color.DarkGray) },
                placeholder = { Text("Search member by name") },
                maxLines = 1,
                shape = RoundedCornerShape(10.dp)
            )
        }
    }
}

@Composable
fun FilterButtons(){
    // ToDo: My end is definitely not on the front today. Will try again after Christmas
    Box(
        modifier = Modifier.fillMaxWidth().height(40.dp).background(pillBackgroundColor).clip(RoundedCornerShape(25.dp))
    ) {
        Row() { }
    }
}