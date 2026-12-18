package com.zion.core.dto

import androidx.room3.ColumnTypeConverter
import com.zion.core.ui_models.ContributionData
import com.zion.core.ui_models.MemberData
import com.zion.core.ui_models.MinutesData
import kotlinx.serialization.json.Json

//abstract class TypeConverter()
class TypeConverter {
    @ColumnTypeConverter
    fun memberListToStr(listVar: List<MemberData>?): String? {
        return listVar?.let { Json.encodeToString(it) }
    }
    @ColumnTypeConverter
    fun memberListStrToList(encodedStr: String?): List<MemberData>?{
        return encodedStr?.let { Json.decodeFromString(it) }
    }
    @ColumnTypeConverter
    fun contributionListToStr(listVar: List<ContributionData>?): String? {
        return listVar?.let { Json.encodeToString(it) }
    }
    @ColumnTypeConverter
    fun contributionListStrToList(encodedStr: String?): List<ContributionData>?{
        return encodedStr?.let { Json.decodeFromString(it) }
    }
    @ColumnTypeConverter
    fun minutesListDataToStr(listVar: List<MinutesData>?): String? {
        return listVar?.let { Json.encodeToString(it) }
    }
    @ColumnTypeConverter
    fun minutesListStrToList(encodedStr: String?): List<MinutesData>?{
        return encodedStr?.let { Json.decodeFromString(it) }
    }
}