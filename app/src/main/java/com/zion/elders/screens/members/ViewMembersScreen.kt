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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zion.core.zion_servers.RegistrationMemberData
import com.zion.elders.R
import com.zion.elders.components.common.ImageButton
import com.zion.elders.components.members.MemberDetailsCard
import com.zion.elders.components.pillBackgroundColor
import com.zion.elders.ui.theme.cardTitle
import com.zion.elders.ui.theme.experimentalBackground
import com.zion.elders.viewmodels.members.ViewMembersViewModel
import kotlinx.coroutines.Dispatchers

@Composable
fun ViewMembersScreen(
    viewMembersViewModel: ViewMembersViewModel = viewModel()
) {
    val context = LocalContext.current
    val state by viewMembersViewModel.uiState.collectAsStateWithLifecycle()
    val queriedMembers = state.registeredMembers

    LaunchedEffect(Unit, Dispatchers.Default) {
        viewMembersViewModel.getRegisteredMembers(context)
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        // Top card
        TopCard(state.registeredMembers)

        // Filter buttons
        FilterButtons()

        queriedMembers.forEach { member ->
            MemberDetailsCard(registrationMemberData = member,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp))
        }
    }
}

@Composable
fun TopCard(registeredMembers: List<RegistrationMemberData>) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 35.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardTitle
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(text = "Active group directory", fontSize = 14.5.sp, color = experimentalBackground)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                // Active members text
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "${registeredMembers.size}", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
                    Text(text = "Active Members", fontSize = 15.sp, color = Color.White)
                }
                ImageButton(
                    buttonLabel = "Add Member",
                    imgRes = R.drawable.group_filled,
                    onClicked = {  },
                    modifier = Modifier.size(width = 100.dp, height = 30.dp)
                )
            }
            TextField(
                value = "",
                onValueChange = { },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                ),
                leadingIcon = { Icon(painterResource(R.drawable.search), contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.DarkGray) },
                placeholder = { Text("Search member by name", fontSize = 15.sp) },
                maxLines = 1,
                shape = RoundedCornerShape(10.dp)
            )
        }
    }
}

@Composable
fun FilterButtons(){
    // ToDo: My end is definitely not on the front today. Will review the potential mess I'm doing
    //  after Christmas
    Row(modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp)) {
        Box(
            modifier = Modifier.fillMaxWidth().height(40.dp).clip(RoundedCornerShape(25.dp))
                .background(pillBackgroundColor)
        )
    }
}