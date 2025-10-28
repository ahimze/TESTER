package com.ahim.pertemuan3
import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PendudukDao {
    @Insert
    fun insert(p: Penduduk)
    @Query("SELECT * FROM Penduduk ORDER BY id ASC")
    fun getAllPenduduk(): LiveData<List<Penduduk>>

    @Query("DELETE FROM penduduk")
    fun deleteAll()

}
