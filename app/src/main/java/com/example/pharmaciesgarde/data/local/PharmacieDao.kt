package com.example.pharmaciesgarde.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PharmacieDao {
    @Query("SELECT * FROM pharmacies")
    suspend fun getAll(): List<Pharmacie>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(pharmacies: List<Pharmacie>)

    @Query("DELETE FROM pharmacies")
    suspend fun deleteAll()
}

