package com.athaya.prak4_354.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Kewarganegaraan::class], version = 1, exportSchema = false)
abstract class DatabaseKewarganegaraan : RoomDatabase() {

    abstract fun kewarganegaraanDao(): KewarganegaraanDao

    companion object {
        @Volatile
        private var INSTANCE: DatabaseKewarganegaraan? = null

        fun getDatabase(context: Context): DatabaseKewarganegaraan {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseKewarganegaraan::class.java,
                    "db_kewarganegaraan"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
