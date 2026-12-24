package com.zion.core.repository

import com.zion.core.dto.EntityConverter
import com.zion.core.dto.Member
import com.zion.core.dto.MemberDAO
import com.zion.core.local_database.AppDatabase
import com.zion.core.network.NetworkManager
import com.zion.core.network.NetworkMode
import com.zion.core.zion_servers.MemberServiceAPI
import com.zion.core.zion_servers.RegistrationMemberData

class MembersRepository(
    private val networkManager: NetworkManager,
    private val memberServiceAPI: MemberServiceAPI,
    private val localDatabaseAPI: AppDatabase
) {
    suspend fun registerMember(member: RegistrationMemberData) {
        // Is this efficient? Let it be sloppy for now. In the future, make use of EntityConverter class.
        // I was thinking of a template function but boy oh boy; it doesn't make sense. I will have
        // to indoctrinate myself over the documentation for that.
        val expectedMemberSchema = Member(
            memberName = member.registrationName,
            memberTelephone = member.registrationTelephoneNumber,
            generatedMemberNumber = member.registrationMemberNumber
        )
        when(networkManager.mode.value){
            NetworkMode.OFFLINE -> localDatabaseAPI.memberDAO().registerMember(expectedMemberSchema)
            NetworkMode.ONLINE -> memberServiceAPI.registerMemberToZS(member)
        }
    }
    suspend fun queryRegisteredMembers(): List<RegistrationMemberData> =
        when(networkManager.mode.value) {
            NetworkMode.ONLINE -> memberServiceAPI.getMembersFromServer()
            NetworkMode.OFFLINE -> localDatabaseAPI.memberDAO().getAllMembers().map { member ->
                RegistrationMemberData(
                    registrationName = member.memberName,
                    registrationTelephoneNumber = member.memberTelephone,
                    registrationMemberNumber = member.generatedMemberNumber
                )
            }
        }
}