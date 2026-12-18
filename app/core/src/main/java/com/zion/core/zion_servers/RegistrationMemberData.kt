package com.zion.core.zion_servers

import kotlinx.serialization.Serializable

@Serializable
data class RegistrationMemberData(
    val registrationName: String,
    val registrationTelephoneNumber: String,
    val registrationMemberNumber: String
)
