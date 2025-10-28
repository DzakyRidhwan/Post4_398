package com.jacky.posttest4_398

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WargaNegaraDao {
    @Insert
    fun insert(wargaNegara: WargaNegara)

    @Query("SELECT * FROM warga_negara_table ORDER BY id ASC")
    fun getAllWarga(): LiveData<List<WargaNegara>>

    @Query("DELETE FROM warga_negara_table")
    fun deleteAll()
}