package com.zion.core.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale.getDefault
import kotlin.random.Random

object Lib {
    fun generateMemberNumber(memberName: String, memberPhoneNumber: String): String{
        // Supposing I have name Ian Mwendwa, phone number 0791930433
        // Generate a unique member number like: ELDR-IANM-0433

        // Split the name into first name and second name. Now, this will break if no space is provided.
        // ToDo: God, remind me to review this concern.
        if (!memberName.contains(" ")){
            // Safely return a message string in the meantime
            return "{Error!}"
        }
        val (firstName, secondName) = memberName.split(" ")
        val firstNameSubstr = firstName.substring(0, 3).uppercase(getDefault())
        val secondNameSubstr = secondName.substring(0, 1).uppercase(getDefault())

        // Cover the case where someone has no phone.
        if (memberPhoneNumber.isEmpty()){
            // Generate a sequence of 4 random integers
            val trailingNumbers = mutableListOf<Int>()

            while (trailingNumbers.size < 5){
                trailingNumbers.add(Random.nextInt(0, 9))

                if (trailingNumbers.size == 4) break
            }
            return "ELDR-$firstNameSubstr$secondNameSubstr-${trailingNumbers.joinToString("")}"
        }
        // Obtain the trailing phone number digits.
        val trailingPhoneNumberDigits = memberPhoneNumber.takeLast(4)
        return "ELDR-$firstNameSubstr$secondNameSubstr-$trailingPhoneNumberDigits"
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentDate(): String{
        return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    }

    // Returns the provided number with a thousand's comma separator.
    fun formatNumber(number: Double): String {
        return "%,d".format(number)
    }
    fun convertMillisToDate(millis: Long): String {
        val formatter = SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
        return formatter.format(millis)
    }
    fun registeredMembersMock(): List<String> {
        // Hardcoded list in the meantime. In the future, this will be obtained from the database
        val registeredMembers = listOf(
            "Wycliffe", "Victor", "Jeff", "Oscar", "Alex", "Juma", "Amos",
            "Solomon", "Geoffrey Mwangi", "Ian", "Jackson", "Evans",
            "Paul"
        )
        return registeredMembers
    }

    fun String.capitalize(): String =
        replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }


    // Takes in the member's full name, and returns a concatenation of the first characters of each name
    fun splitName(fullName: String): String {
        val (mFirstName, mLastName) = fullName.split(" ")
        val firstChar = mFirstName.substring(0, 1).capitalize()
        val lastChar = mLastName.substring(0, 1).capitalize()
        return firstChar + lastChar
    }
}