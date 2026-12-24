// Created on 23/12/2026

// Common class constructors/objects declared here. It was too tedious initializing them everytime.

package com.zion.core

import android.content.Context
import com.zion.core.local_database.AppDatabase
import com.zion.core.network.NetworkManager
import com.zion.core.network.NetworkMode
import com.zion.core.repository.MembersRepository
import com.zion.core.zion_servers.ConnectionInitializer
import com.zion.core.zion_servers.MemberServiceAPI
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CommonEntities(context: Context) {

    private val connectionInitializer = ConnectionInitializer()
    private val networkManager = NetworkManager(connectionInitializer)
    private val memberServiceApi = MemberServiceAPI()
    private val localDatabaseMediator = AppDatabase

    private val _membersRepository = MembersRepository(
        networkManager = networkManager,
        memberServiceAPI = memberServiceApi,
        localDatabaseAPI = localDatabaseMediator.getDatabaseInstance(context)
    )

    fun getMembersRepository(): MembersRepository {
        return _membersRepository
    }

    suspend fun getNetworkMode(): NetworkMode = coroutineScope {
        val networkModeResult = async { networkManager.initialize() }
        return@coroutineScope networkModeResult.await()
    }
}