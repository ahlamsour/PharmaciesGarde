package com.example.pharmaciesgarde.repository

import android.content.Context
import com.example.pharmaciesgarde.data.local.AppDatabase
import com.example.pharmaciesgarde.data.local.Pharmacie
import com.example.pharmaciesgarde.data.remote.RetrofitClient
import com.example.pharmaciesgarde.utils.NetworkUtils

class PharmacieRepository(private val context: Context) {

    private val dao = AppDatabase.getInstance(context).pharmacieDao()
    private val api = RetrofitClient.apiService

    suspend fun getPharmacies(): Pair<List<Pharmacie>, Boolean> {
        return if (NetworkUtils.isInternetAvailable(context)) {
            try {
                val apiList = api.getPharmacies()
                val roomList = apiList.map {
                    Pharmacie(id = it.id, name = it.name, address = it.address, phone = it.phone)
                }
                dao.deleteAll()
                dao.insertAll(roomList)
                Pair(roomList, false)
            } catch (e: Exception) {
                Pair(dao.getAll(), true)
            }
        } else {
            Pair(dao.getAll(), true)
        }
    }
}

