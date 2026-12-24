package com.zion.elders.viewmodels.members

import android.content.Context
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zion.core.CommonEntities
import com.zion.core.zion_servers.RegistrationMemberData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ViewMemberDataState(
    val registeredMembers: List<RegistrationMemberData> = emptyList()
)
class ViewMembersViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(ViewMemberDataState())
    val uiState = _uiState.asStateFlow()

    fun getRegisteredMembers(context: Context) {
        viewModelScope.launch {
            val queriedMembers = CommonEntities(context).getMembersRepository().queryRegisteredMembers()
            _uiState.update {
                it.copy(
                    registeredMembers = queriedMembers
                )
            }
        }
    }
}