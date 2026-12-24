// Created on 18/12/2026.

// Middleman for contacting Zion Servers. It's really as succinct as it sounds
//
//
package com.zion.core.zion_servers

import android.util.Log
import com.zion.core.BASE_DEV_URL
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
import kotlinx.serialization.json.Json

class MemberServiceAPI {
    private val client = HttpClient(CIO){
        install(ContentNegotiation){
            json()
        }
    }

    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }

    suspend fun registerMemberToZS(registrationMemberData: RegistrationMemberData){
        val response = client.post("${BASE_DEV_URL}/zion_elders"){
            contentType(ContentType.Application.Json)
            setBody(registrationMemberData)
        }
        Log.w("SERVER_RESP", "${response.status}")
        Log.w("SERVER_RESP", response.bodyAsText())
    }
    suspend fun getMembersFromServer(): List<RegistrationMemberData> {
        val response = client.get("${BASE_DEV_URL}/all_members")
        return json.decodeFromString<List<RegistrationMemberData>>(response.bodyAsText())
    }
}