package com.zion.core.dto

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface MeetingsDAO {
    @Insert
    suspend fun createMeetingEntry(meeting: Meeting)
}