package com.ahim.pertemuan3

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Penduduk(
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    var nama: String = "",
    var nik: String = "",
    var kabupaten: String = "",
    var kecamatan: String = "",
    var desa: String = "",
    var rt: String = "",
    var rw: String = "",
    var jenisKelamin: String = "",
    var statusPernikahan: String = ""
)