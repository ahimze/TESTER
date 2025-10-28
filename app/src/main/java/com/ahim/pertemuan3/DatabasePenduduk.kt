package com.ahim.pertemuan3
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities=[Penduduk::class], version=1)
abstract class DatabasePenduduk: RoomDatabase() {
    abstract fun pendudukDao(): PendudukDao
    companion object {
        @Volatile private var INSTANCE: DatabasePenduduk? = null
        fun getDatabase(context: Context): DatabasePenduduk = INSTANCE ?: synchronized(this){
            Room.databaseBuilder(context, DatabasePenduduk::class.java, "db_penduduk").build().also{ INSTANCE = it }
        }
    }
}