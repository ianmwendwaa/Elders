package com.zion.core.dto

import androidx.room3.ColumnTypeConverter
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.zion.core.ui_models.ContributionData
import com.zion.core.ui_models.MemberData
import com.zion.core.ui_models.MinutesData
import java.text.NumberFormat
import java.util.Locale

@Entity("zion_elders_table")
data class Member(
    @PrimaryKey(autoGenerate = true, algorithm = PrimaryKey.Algorithm.AUTOINCREMENT) val memberId: Int = 0,
    val memberName: String,
    val memberTelephone: String,
    val generatedMemberNumber: String
)


@Entity("weekly_meeting_data")
data class Meeting(
    @PrimaryKey(autoGenerate = true) val meetingId: Int = 0,
    val meetingDate: String,
    val meetingTitle: String,
    val meetingAttendees: List<MemberData>,
    val contributionData: List<ContributionData>,
    val minutesData: List<MinutesData>
)

@Entity("registered_projects")
data class Project(
    @PrimaryKey(autoGenerate = true) val projectId: Int = 0,
    val projectTitle: String,
    val projectTarget: Double

){
    val formattedContribution: String get() = NumberFormat.getInstance(Locale.US).format(0)
    val formattedTarget: String get() = NumberFormat.getInstance(Locale.US).format(projectTarget)
}