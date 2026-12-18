package com.zion.elders.screens.meetings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.zion.core.utils.Lib
import com.zion.elders.R
import com.zion.elders.components.common.DatePickerComponent
import com.zion.elders.components.common.SystemForm
import com.zion.elders.components.backgroundColor
import com.zion.elders.components.cardColor
import com.zion.elders.components.common.BackButton
import com.zion.elders.components.systemFormColor
import com.zion.elders.navigation.ROUTE_MINUTES_SCREEN
import com.zion.elders.ui.theme.cardTitle
import com.zion.elders.ui.theme.experimentalBackground
import com.zion.elders.ui.theme.moneyTextColor
import com.zion.elders.viewmodels.meetinglog.ContributionData
import com.zion.elders.viewmodels.meetinglog.MeetingEntryViewModel

data class AttendeeData(
    val attendeeName: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogMeetingDataScreen(
    navController: NavHostController,
    meetingEntryViewModel: MeetingEntryViewModel = viewModel()
){
    val viewModelState by meetingEntryViewModel.uiState.collectAsStateWithLifecycle()
//    val contributionsList = remember { mutableStateListOf<ContributionData>() }
    val contributionsList = viewModelState.contributionsList
    val totalContribution by remember {
        derivedStateOf {
            contributionsList.sumOf { it.contributionAmt }
        }
    }
    val members = Lib.registeredMembersMock()
    val attendeeList = remember { mutableStateListOf<AttendeeData>() }

    Column(
       modifier = Modifier
           .fillMaxSize()
           .verticalScroll(rememberScrollState())
           .background(backgroundColor),
       verticalArrangement = Arrangement.spacedBy(3.dp)
   ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 40.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            BackButton(navController)
            Text(text = "Meeting Logger", color = Color.Black, fontSize = 21.sp, fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center)
        }
       // Meeting preliminary data (date, title)
       SystemForm(
           modifier = Modifier
               .padding(start = 16.dp, end = 16.dp, top = 20.dp)
               .fillMaxWidth()
       ) {
           Text(text = "Log New Meeting Data", color = cardTitle, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
           Spacer(modifier = Modifier
               .fillMaxWidth()
               .height(1.dp)
               .background(Color.LightGray))
           Text(text = "Meeting date", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color.Gray)

           Box(modifier = Modifier
               .fillMaxWidth()
               .height(50.dp)
           ){
               TextField(
                   value = viewModelState.datePicked?.let { Lib.convertMillisToDate(it) } ?: "",
                   onValueChange = { },
                   modifier = Modifier.fillMaxSize(),
                   enabled = false,
                   readOnly = true,
                   textStyle = TextStyle(
                       color = Color.DarkGray,
                       fontSize = 14.sp
                   ),
                   placeholder = {
                       Text(text = "dd/MM/yyyy", fontSize = 14.sp)
                   },
                   trailingIcon = {
                       Icon(painterResource(R.drawable.date_edit_field_trailing_icon), contentDescription = "trailing_icon", tint = Color.Gray)
                   },
                   shape = RoundedCornerShape(7.dp),
                   colors = TextFieldDefaults.colors(
                       disabledContainerColor = cardColor,
                       disabledPlaceholderColor = Color.LightGray,
                   )
               )
               Box(modifier = Modifier
                   .matchParentSize()
                   .clickable(
                       true,
                       onClick = { meetingEntryViewModel.onChangeDateDialogVisibility(true) }))
           }

           if (viewModelState.showDatePickerDialog) {
               DatePickerComponent(
                   onDateSelected = { meetingEntryViewModel.onDateSelectionChanged(it) },
                   onDismiss = { meetingEntryViewModel.onChangeDateDialogVisibility(false) }
               )
           }
           Text(text = "Meeting Title", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color.Gray)

           TextField(
               value = viewModelState.minutesTitle,
               onValueChange = {
                   meetingEntryViewModel.onMinutesTitleChanged(it)
               },
               placeholder = {
                   Text(text = "Meeting title", fontSize = 14.sp)
               },
               shape = RoundedCornerShape(7.dp),
               colors = TextFieldDefaults.colors(
                   focusedContainerColor = Color.White,
                   unfocusedContainerColor = Color.White,
                   disabledContainerColor = Color.White,
                   focusedIndicatorColor = Color.Transparent,
                   unfocusedIndicatorColor = Color.Transparent
               ),
               textStyle = TextStyle(
                   fontSize = 14.sp,
                   color = Color.Black
               ),
               modifier = Modifier.height(50.dp),
               singleLine = true,
               keyboardOptions = KeyboardOptions(
                   capitalization = KeyboardCapitalization.Words,
                   imeAction = ImeAction.Done
               )
           )
           Text(text = "Select member attendee", fontSize = 13.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
           Box(
               modifier = Modifier
                   .fillMaxWidth()
                   .height(48.dp)
           ){
               TextField(
                   value = viewModelState.selectedMember,
                   onValueChange = { },
                   readOnly = true,
                   enabled = false,
                   trailingIcon = {
                       Icon(painterResource(R.drawable.arrow_drop_down), contentDescription = null, tint = Color.Gray)
                   },
                   shape = RoundedCornerShape(7.dp),
                   colors = TextFieldDefaults.colors(
                       disabledContainerColor = Color.White,
                   ),
                   modifier = Modifier.height(48.dp),
                   textStyle = TextStyle(
                       color = Color.DarkGray,
                       fontSize = 14.sp,
                       fontWeight = FontWeight.SemiBold
                   )
               )
               Box(
                   modifier = Modifier
                       .matchParentSize()
                       .clickable(
                           enabled = true,
                           onClick = { meetingEntryViewModel.onChangeDropDownMenuVisibility(true) })
                       .background(Color.Transparent)
               )
           }
           DropdownMenu(
               expanded = viewModelState.selectAttendeeDropDownExpanded,
               onDismissRequest = { meetingEntryViewModel.onChangeDropDownMenuVisibility(false) },
               containerColor = systemFormColor,
               shape = RoundedCornerShape(12.dp)
           ) {
                members.forEachIndexed { index, member ->
                    DropdownMenuItem(
                        text = { Text(text = member, fontSize = 13.sp, color = Color.Black) },
                        onClick = {
                            meetingEntryViewModel.setAttendeeMember(members[index])
                            meetingEntryViewModel.onChangeDropDownMenuVisibility(false)
                        }
                    )
                }
           }
           Button(
               colors = ButtonDefaults.buttonColors(
                   containerColor = experimentalBackground
               ),
               shape = RoundedCornerShape(7.dp),
               onClick = {
                   appendAttendee(attendeeList, viewModelState.selectedMember)
               }
           ) {
               Text(text = "Append attendee", color = Color.White, fontSize = 14.sp)
           }
           Row(
               modifier = Modifier.fillMaxWidth(),
               horizontalArrangement = Arrangement.SpaceBetween
           ) {
               Text(text = "Attendee", color = experimentalBackground, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)

               Row(
                   horizontalArrangement = Arrangement.SpaceBetween,
                   verticalAlignment = Alignment.CenterVertically
               ) {
                   Text(text = "Count:", color = experimentalBackground, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                   Text(text = attendeeList.size.toString(), color = experimentalBackground, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
               }
           }
           Spacer(
               modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.LightGray)
           )

           if (attendeeList.isEmpty()) {
               Text(text = "No attendee recorded.", fontStyle = FontStyle.Italic, fontSize = 14.sp, color = Color.Gray)
           } else {
               attendeeList.forEach { attendee ->
                   Row(
                       modifier = Modifier.fillMaxWidth(),
                       horizontalArrangement = Arrangement.Start,
                       verticalAlignment = Alignment.CenterVertically
                   ) {
                       Text(text = attendee.attendeeName, color = experimentalBackground, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                   }
               }
           }
       }

       // Append contributions' form
       SystemForm(
           modifier = Modifier.padding(start = 16.dp, end = 16.dp)
       ) {
           Text(text = "Append Contributions", fontSize = 14.sp, color = cardTitle, fontWeight = FontWeight.SemiBold)
           Spacer(modifier = Modifier
               .fillMaxWidth()
               .height(1.dp)
               .background(Color.LightGray))

           Text("Select member", fontSize = 13.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)

           Box(
               modifier = Modifier
                   .fillMaxWidth()
                   .height(48.dp)
           ){
               TextField(
                   value = viewModelState.selectedMember,
                   onValueChange = { },
                   readOnly = true,
                   enabled = false,
                   trailingIcon = {
                       Icon(painterResource(R.drawable.arrow_drop_down), contentDescription = null, tint = Color.Gray)
                   },
                   shape = RoundedCornerShape(7.dp),
                   colors = TextFieldDefaults.colors(
                       disabledContainerColor = Color.White,
                   ),
                   modifier = Modifier.height(48.dp),
                   textStyle = TextStyle(
                       color = Color.DarkGray,
                       fontSize = 14.sp,
                       fontWeight = FontWeight.SemiBold
                   )
               )
               Box(modifier = Modifier
                   .matchParentSize()
                   .background(Color.Transparent)
                   .clickable(enabled = true, onClick = {
                       meetingEntryViewModel.onChangeDropDownMenuVisibility(true)
                   })
               )

               DropdownMenu(
                   expanded = viewModelState.selectMemberDropDownExpanded,
                   onDismissRequest = { meetingEntryViewModel.onChangeDateDialogVisibility(false) },
                   containerColor = systemFormColor,
                   shape = RoundedCornerShape(12.dp),
                   modifier = Modifier.fillMaxWidth(0.7f)
               ) {
                   members.forEachIndexed { index, member ->
                       DropdownMenuItem(
                           text = { Text(member, fontSize = 15.sp, color = Color.DarkGray) },
                           onClick = {
                               meetingEntryViewModel.setSelectedMember(members[index])
                               meetingEntryViewModel.onChangeDropDownMenuVisibility(false) // hide the dropdown once a selection is made
                           },
                           contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                       )
                   }
               }
           }
           Row(
               modifier = Modifier.fillMaxWidth(),
               horizontalArrangement = Arrangement.SpaceBetween,
               verticalAlignment = Alignment.CenterVertically
           ) {
               Text("Contribution", fontSize = 13.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
               Text(text = "Ksh.${viewModelState.sliderValue}", fontSize = 13.sp, color = moneyTextColor, fontWeight = FontWeight.SemiBold)
           }

           // @ToDo: Proposal: Should this be swapped with a text field? It's low-key difficult to deal with
           Slider(
               value = viewModelState.sliderValue,
               onValueChange = {
                   meetingEntryViewModel.onSliderValueChanged(it)
               },
               valueRange = 50f..200f,
               // ((max - min)/desired_steps (eg. 10))-1
               steps = 2,
               colors = SliderDefaults.colors(
                   thumbColor = experimentalBackground,
                   activeTickColor = cardColor,
                   activeTrackColor = experimentalBackground,
                   inactiveTickColor = experimentalBackground
               )
           )
           Button(
               onClick = {
                   meetingEntryViewModel.appendContribution(ContributionData(viewModelState.selectedMember, (viewModelState.sliderValue).toInt()))
//                   appendContribution(contributionsList, viewModelState.selectedMember, (viewModelState.sliderValue).toInt())
               },
               shape = RoundedCornerShape(8.dp),
               colors = ButtonDefaults.buttonColors(
                   containerColor = experimentalBackground
               ),
               modifier = Modifier.align(Alignment.End)
           ) {
               Text(text = "Push Contribution", color = Color.White, fontSize = 13.sp)
           }
       }
       // Appended contributions list
       SystemForm(
           modifier = Modifier.padding(start = 16.dp, end = 16.dp)
       ) {
           Row(
               modifier = Modifier.fillMaxWidth(),
               horizontalArrangement = Arrangement.SpaceBetween,
               verticalAlignment = Alignment.CenterVertically
           ) {
               Text(text = "Contributions", color = cardTitle, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
               Text(text = "Total: Ksh.$totalContribution", color = moneyTextColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
           }
           Spacer(modifier = Modifier
               .fillMaxWidth()
               .height(1.dp)
               .background(Color.LightGray))

           // Member data
           if (contributionsList.isEmpty()){
               Text(text = "No contributions pushed yet.", fontStyle = FontStyle.Italic, fontSize = 13.sp, color = Color.Gray)
           } else {
               contributionsList.forEach { (contributorsName, contributionAmt) ->
                   ContributionsListItem(contributorsName, contributionAmt)
               }
           }
       }

       SystemForm(
           modifier = Modifier.padding(start = 16.dp, end = 16.dp)
       ) {
           Text(text = "Meeting Minutes", fontWeight = FontWeight.SemiBold, color = cardTitle, fontSize = 14.sp)
           Spacer(modifier = Modifier
               .fillMaxWidth()
               .height(1.dp)
               .background(Color.LightGray))

           Box(
               modifier = Modifier
                   .fillMaxWidth()
                   .height(100.dp)
                   .background(Color.Transparent)
           ){
               TextField(
                   value = "",
                   onValueChange = { },
                   readOnly = true,
                   enabled = false,
                   placeholder = {
                       Text(text = "Click to record meeting minutes", fontSize = 13.sp)
                   },
                   modifier = Modifier
                       .fillMaxSize()
                       .clickable(true, onClick = {
                           navController.navigate(ROUTE_MINUTES_SCREEN)
                       }),
                   colors = TextFieldDefaults.colors(
                       disabledContainerColor = cardColor,
                       disabledPlaceholderColor = Color.Gray
                   ),
                   shape = RoundedCornerShape(7.dp)
               )
               Box(
                   modifier = Modifier
                       .matchParentSize()
                       .clip(RoundedCornerShape(7.dp))
                       .clickable(enabled = true) {
                           navController.navigate(ROUTE_MINUTES_SCREEN)
                       }
               )
           }
       }
       Button(
           onClick = {
//               meetingEntryViewModel.saveMeetingEntry(
//                   Meeting(
//                       meetingDate = viewModelState.datePicked.toString(),
//                       meetingTitle = viewModelState.minutesTitle,
//                       meetingAttendees = attendeeList,
//                       contributionData = contributionsList,
//                       minutesData =
//                   ),
//                   context = context
//               )
           },
           shape = RoundedCornerShape(8.dp),
           colors = ButtonDefaults.buttonColors(
               containerColor = experimentalBackground
           ),
           modifier = Modifier
               .padding(start = 16.dp, end = 16.dp, bottom = 20.dp)
               .fillMaxWidth()
               .height(40.dp)
       ) {
           Text(text = "Save meeting data", fontSize = 14.sp, color = Color.White)}
   }
}

private fun appendContribution(contributionList: MutableList<ContributionData>, name: String, amt: Int){
    if (name.isEmpty() && amt.toString().isEmpty()) return
    if (name == "Select Member") return
    contributionList.add(ContributionData(name, amt))
}

private fun appendAttendee(attendeeList: MutableList<AttendeeData>, name: String){
    attendeeList.add(AttendeeData(name))
}
@Composable
fun ContributionsListItem(
    contributorsName: String,
    contributionAmt: Int
){
    // Yes, I know I named it contributee
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(contributorsName, fontWeight = FontWeight.SemiBold, color = Color.Gray)
        Text(text = "Ksh.$contributionAmt", fontWeight = FontWeight.SemiBold, color = Color(0xFF50C878))
    }
}

@Preview
@Composable
fun CreateMeetingPreview(){
    LogMeetingDataScreen(rememberNavController())
}
