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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zion.core.utils.Lib
import com.zion.core.zion_servers.RegistrationMemberData
import com.zion.elders.R
import com.zion.elders.components.common.UtilityButton
import com.zion.elders.components.systemFormColor
import com.zion.elders.ui.theme.cardTitle
import com.zion.elders.ui.theme.moneyTextColor

@Composable
fun MemberDetailsCard(
    modifier: Modifier = Modifier,
    registrationMemberData: RegistrationMemberData
){
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = systemFormColor
        ),
        shape = RoundedCornerShape(13.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            MemberNameTag(registrationMemberData.registrationName)
            Column(
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(13.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = registrationMemberData.registrationName,
                        fontSize = 17.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                    // In this position, it pushes the utility buttons out of view (unless rotated)
//                    MemberRankTag()
                }
                Text(text = registrationMemberData.registrationTelephoneNumber, fontSize = 14.sp, color = Color.DarkGray)
                Text(text = registrationMemberData.registrationMemberNumber, fontSize = 14.sp, color = Color.Gray, fontWeight = FontWeight.SemiBold)
            }
            Spacer(modifier = Modifier.width(40.dp))

            // Member data manipulation utils
            Row {
                UtilityButton(R.drawable.call, iconTint = moneyTextColor) { }
                UtilityButton(R.drawable.content_copy) { }
                UtilityButton(R.drawable.edit) { }
                UtilityButton(R.drawable.delete_forever, iconTint = Color.Red) { }
            }
        }
    }
}

@Composable
fun MemberNameTag(memberFullName: String) {
    Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(cardTitle), contentAlignment = Alignment.Center){
        Text(text = Lib.splitName(memberFullName), fontSize = 15.sp, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}
@Composable
fun MemberRankTag(){
    Box(
        modifier = Modifier.width(75.dp).height(35.dp).clip(RoundedCornerShape(25.dp)).background(cardTitle),
        contentAlignment = Alignment.Center
    ) {
       Text(text = "rank_tag", fontSize = 13.sp, color = Color.White)
    }
}