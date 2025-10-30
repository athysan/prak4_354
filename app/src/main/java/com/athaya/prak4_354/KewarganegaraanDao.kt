package com.athaya.prak4_354.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface KewarganegaraanDao {

    @Insert
    fun insertData(kewarganegaraan: Kewarganegaraan)

    @Query("SELECT * FROM tabel_kewarganegaraan")
    fun getAllData(): List<Kewarganegaraan>

    @Query("DELETE FROM tabel_kewarganegaraan")
    fun deleteAll()
}
