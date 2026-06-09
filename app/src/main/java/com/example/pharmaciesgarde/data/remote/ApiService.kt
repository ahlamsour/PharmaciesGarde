package com.example.pharmaciesgarde.data.remote

import retrofit2.http.GET

data class PharmacieApi(
    val id: String,
    val name: String,
    val address: String,
    val phone: String
)

interface ApiService {
    @GET("pharmacies")
    suspend fun getPharmacies(): List<PharmacieApi>
}