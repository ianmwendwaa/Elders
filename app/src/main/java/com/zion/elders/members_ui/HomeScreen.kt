package com.zion.elders.members_ui

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zion.core.R
import com.zion.elders.components.common.BoxLabel
import com.zion.elders.components.common.ImageButton
import com.zion.elders.components.common.UtilityButton
import com.zion.elders.ui.theme.experimentalBackground

data class FeedData(val date: String,
    val totalContribution: Float,
    val memberCount: Int
)
@Composable
fun HomeScreen(){
    val mockProjectFeedData = listOf(
        ProjectFeedData("Keyboard Contribution", 15000.0f, 20000.0f)
    )
    val mockFeedData = listOf(
        FeedData("06/12/2026", 150.0f, 10),
        FeedData("13/12/2026", 100.0f, 4),
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        item {
            Text(text = "Hello Member!", fontWeight = FontWeight.SemiBold, fontSize = 19.sp, color = Color.Black)
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                // Hamburger Icon
                UtilityButton(com.zion.elders.R.drawable.hamburger_menu) { }
                // Notifications Button
                UtilityButton(com.zion.elders.R.drawable.notifications_icon) { }
            }
        }
        // Projects section
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Projects' History", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                BoxLabel(boxLabel = "View All")
            }
            LazyRow(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                item {
                    mockProjectFeedData.forEach { projectFeedData ->
                        ProjectFeedComponent(projectFeedData)
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Projects History", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.Black)
                BoxLabel("View All")
            }
            mockFeedData.forEach { feedData ->
                MinutesFeedComponent(feedData)
            }
        }
    }
}
data class ProjectFeedData(
    val projectTitle: String,
    val amountContributed: Float,
    val targetAmount: Float
)
@Composable
fun ProjectFeedComponent(
    projectFeedData: ProjectFeedData
){
  Card(
      modifier = Modifier.size(200.dp, 100.dp),
      shape = RoundedCornerShape(25.dp)
  ) {
      Column(
          Modifier.padding(16.dp),
          horizontalAlignment = Alignment.Start
      ) {
          // Project completion status
          BoxLabel("99%")
          Spacer(modifier = Modifier.height(150.dp).fillMaxWidth())

          Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
              Text(text = "Total Amount Contributed: ${projectFeedData.amountContributed}", fontSize = 16.sp, color = Color.DarkGray, fontWeight = FontWeight.SemiBold)
              Text("•", fontWeight = FontWeight.Bold, color = Color.DarkGray)
              Text(text = "Target: ${projectFeedData.targetAmount}", fontSize = 16.sp, color = Color.DarkGray, fontWeight = FontWeight.SemiBold)
          }
          // Project title
          Text(text = projectFeedData.projectTitle)
      }
  }
}
@Composable
fun MinutesFeedComponent(
    feedData: FeedData
){
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF4F4F4)
        ),
        shape = RoundedCornerShape(25.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            // Photo placeholder
            Box(
                modifier = Modifier.fillMaxWidth()
                    .height(150.dp)
                    .background(experimentalBackground.copy(0.2f), RoundedCornerShape(13.dp))
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // Date when minutes were recorded
                Text(
                    text = feedData.date,
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.SemiBold
                )
                // Total Contribution
                BoxLabel("Ksh.${feedData.totalContribution}")
            }
            // Attendee count data
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Text(text = "Members that attended: ", fontSize = 16.sp, color = Color.DarkGray)
                Text(text = "${feedData.memberCount}", fontSize = 16.sp, color = Color.DarkGray, fontWeight = FontWeight.SemiBold)
            }

            // See more button
            ImageButton(Modifier.align(Alignment.End),"See more", onClicked = {}, imgRes = com.zion.elders.R.drawable.ic_right_button)
        }
    }
}