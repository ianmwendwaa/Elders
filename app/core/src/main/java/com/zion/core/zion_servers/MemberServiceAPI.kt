// Created on 18/12/2026. API middleman for member related services (CRUD of member data)
package com.zion.core.zion_servers

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json

class MemberServiceAPI {
    private val client = HttpClient(CIO){
        install(ContentNegotiation){
            json()
        }
    }

    suspend fun registerMemberToZS(registrationMemberData: RegistrationMemberData){
        val response = client.post("http://192.168.8.104:8080/zion_elders"){
            contentType(ContentType.Application.Json)
            setBody(registrationMemberData)
        }
        Log.w("SERVER_RESP", "${response.status}")
        Log.w("SERVER_RESP", response.bodyAsText())
    }
    suspend fun getMembersFromServer(): List<RegistrationMemberData> {
        val response = client.get("http://")
    }
}