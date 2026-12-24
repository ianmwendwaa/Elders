package com.zion.elders.viewmodels.meetinglog

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zion.core.dto.Meeting
import com.zion.core.local_database.AppDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Collections.emptyList

data class ContributionData(
    val contributorsName: String,
    val contributionAmt: Int
)
data class AttendeeData(
    val attendeeName: String
)
data class MeetingDataEntry(
    val showDatePickerDialog: Boolean = false, // Visibility state of the date picker
    val datePicked: Long ?= null, // Date picked variable from the date picker dialog
    val minutesTitle: String = "", // Title of the minutes
    val sliderValue: Float = 50.0f, // Contribution's slider value (initial value is 50)
    val contributionsList: List<ContributionData> = emptyList(), // To populate the list of contributions
    val attendeeList: List<AttendeeData> = emptyList(),
    val totalContributions: Int = 0, // Summation of the day's contribution
    val selectedAttendee: String = "Select attendee",
    val selectedMember: String = "Select Member", // Default value of the contributor selected
    val selectMemberDropDownExpanded: Boolean = false,
    val selectAttendeeDropDownExpanded: Boolean = false
)

class MeetingEntryViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(MeetingDataEntry())
    val uiState: StateFlow<MeetingDataEntry> = _uiState.asStateFlow()

    fun onMinutesTitleChanged(newTitle: String) {
        _uiState.update {
            it.copy(
                minutesTitle = newTitle
            )
        }
    }

    fun onDateSelectionChanged(selectedDate: Long?){
        _uiState.update{
            it.copy(
                datePicked = selectedDate
            )
        }
    }
    fun onChangeDateDialogVisibility(isVisible: Boolean){
        if (_uiState.value.showDatePickerDialog != isVisible){
            _uiState.update {
                it.copy(
                    showDatePickerDialog = isVisible
                )
            }
        }
    }

    fun setSelectedMember(member: String) {
        _uiState.update {
            it.copy(
                selectedMember = member,
            )
        }
    }

    fun setAttendeeMember(member: String) {
        _uiState.update {
            it.copy(
                selectedAttendee = member
            )
        }
    }
    fun onChangeDropDownMenuVisibility(isVisible: Boolean) {
        _uiState.update {
            it.copy(
                selectMemberDropDownExpanded = isVisible
            )
        }
    }

    fun onSliderValueChanged(newSliderValue: Float) {
        _uiState.update {
            it.copy(
                sliderValue = newSliderValue
            )
        }
    }

    fun appendContribution(contributionData: ContributionData){
        _uiState.update {
            it.copy(
                contributionsList = it.contributionsList + contributionData
            )
        }
    }

    fun appendAttendee(attendeeData: AttendeeData) {
        _uiState.update {
            it.copy(
                attendeeList = it.attendeeList + attendeeData
            )
        }
    }

    fun saveMeetingEntry(meetingData: Meeting, context: Context){
        try {
            viewModelScope.launch {
                AppDatabase.getDatabaseInstance(context).meetingsDAO().createMeetingEntry(meetingData)
            }
        } catch (e: Exception) {
            e.message?.let { Log.e("MEETING_ENTRY_ERR", it) }
        }
    }
}