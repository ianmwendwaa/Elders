package com.zion.elders.server_init

import com.zion.core.BASE_DEV_URL
import com.zion.core.zion_servers.RegistrationMemberData
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.Test

class ServerInit {
    private val client = HttpClient(CIO){
        install(ContentNegotiation){
            json()
        }
    }
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }
    @Test
    fun test_server_conn(){
        // Expect OK, with body "Hello Ian! Seeing this message means that Mirage is up and ready to get her hands dirty."
        runBlocking {
            val response = client.get("http://127.0.0.1:8080/")
            assertEquals(HttpStatusCode.OK, response.status)
            println("Response: ${response.bodyAsText()}")
        }
    }

    @Test
    fun query_registered_members(){
        runBlocking {
            val response = client.get("${BASE_DEV_URL}/all_members")
            val queriedMembers = json.decodeFromString<List<RegistrationMemberData>>(response.bodyAsText())
            queriedMembers.forEach { member ->
                println(member)
            }
            assertEquals(HttpStatusCode.OK, response.status)
        }

    }
}