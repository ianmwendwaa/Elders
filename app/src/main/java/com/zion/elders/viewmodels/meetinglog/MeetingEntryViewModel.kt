package com.zion.elders.viewmodels.meetinglog

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.Collections.emptyList

data class ContributionData(
    val contributorsName: String,
    val contributionAmt: Int
)
data class MeetingDataEntry(
    val showDatePickerDialog: Boolean = false, // Visibility state of the date picker
    val datePicked: Long ?= null, // Date picked variable from the date picker dialog
    val minutesTitle: String = "", // Title of the minutes
    val sliderValue: Float = 50.0f, // Contribution's slider value (initial value is 50)
    val contributionsList: MutableList<ContributionData> = emptyList(), // To populate the list of contributions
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
        val tempContributionsContainer: MutableList<ContributionData> = emptyList<ContributionData>()
        tempContributionsContainer.add(contributionData)
        _uiState.update {
            it.copy(
                contributionsList = tempContributionsContainer
            )
        }
    }
}