package com.example.testpractic.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.testpractic.domain.Georg

@Dao
interface GeorgDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(georgs: List<Georg>)

    @Query("SELECT * FROM georg WHERE number=:number")
    suspend fun findFioByNumber(number: Int): List<Georg>

    @Query("SELECT * FROM georg")
    suspend fun findAll(): List<Georg>

    @Query("DELETE FROM georg WHERE id =:georgId")
    suspend fun deleteNumber(georgId: Long)

    @Query("SELECT * FROM georg WHERE fio LIKE :searchQuery OR CAST(number AS TEXT) LIKE :searchQuery")
    suspend fun  searchGeorgs(searchQuery: String): List<Georg>


}