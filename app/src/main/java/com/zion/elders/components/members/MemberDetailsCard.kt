package com.zion.elders.components.members

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zion.elders.R
import com.zion.elders.components.common.UtilityButton
import com.zion.elders.components.systemFormColor
import com.zion.elders.ui.theme.cardTitle

@Composable
fun MemberDetailsCard(
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = systemFormColor
        ),
        shape = RoundedCornerShape(13.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            Box(modifier = Modifier.size(50.dp).background(cardTitle), contentAlignment = Alignment.Center){
                Text(text = "FL", fontSize = 17.sp, color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.SemiBold)
            }
            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Member Name",
                        fontSize = 18.sp,
                        color = androidx.compose.ui.graphics.Color.Black
                    )
                    MemberRankTag()
                }
                Text(text = "Phone number", fontSize = 15.sp, color = androidx.compose.ui.graphics.Color.DarkGray)
            }
            Spacer(modifier = Modifier.width(150.dp))

            // Member data manipulation utils
            Row {
                UtilityButton(R.drawable.call) { }
                UtilityButton(R.drawable.content_copy) { }
                UtilityButton(R.drawable.edit) { }
                UtilityButton(R.drawable.delete_forever) { }
            }
        }
    }
}

@Composable
fun MemberRankTag(){
    Box(
        modifier = Modifier.width(75.dp).height(35.dp).background(cardTitle).clip(RoundedCornerShape(25.dp)),
        contentAlignment = Alignment.Center
    ) {
       Text(text = "rank_tag", fontSize = 16.sp, color = androidx.compose.ui.graphics.Color.White)
    }
}