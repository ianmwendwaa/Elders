// Created on 23/12/2026.
//
// It's her birthday today, and so naturally I have to act like she doesn't exist and serve God instead.
//
// Class converting Room database entities to project-bound data class blueprints. It wasn't giving
// making new classes everytime, so this ought to work.

// I just figured out that I can spare my brain cells for something else. Instead, I can manually
// map variables to match the expected return type. I'm leaving this here just in case though.

package com.zion.core.dto

import com.zion.core.zion_servers.RegistrationMemberData

class EntityConverter {
    fun Member.toRegistrationEntity(): RegistrationMemberData {
        return RegistrationMemberData(
            registrationName = this.memberName,
            registrationTelephoneNumber = this.memberTelephone,
            registrationMemberNumber = this.generatedMemberNumber
        )
    }
//    inline fun<reified Tx, reified Ty> convertFromEntXToY(from: Tx): Ty {
//        val target = Ty::class.java
//    }
}