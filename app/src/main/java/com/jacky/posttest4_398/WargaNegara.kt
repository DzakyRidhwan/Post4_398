package com.jacky.posttest4_398

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "warga_negara_table")
data class WargaNegara(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val namaLengkap: String,
    val nik: String,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: String,
    val rw: String,
    val jenisKelamin: String,
    val statusPernikahan: String
)