
package com.example.cinefacil.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.cinefacil.domain.Filme

@Database(
    entities = [Filme::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseHelper : RoomDatabase() {
    abstract fun filmeDao(): FilmeDao
    companion object {
        @Volatile
        private var INSTANCE: DatabaseHelper? = null
        fun getInstance(context: Context): DatabaseHelper {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseHelper::class.java,
                    "cinefacil.db"
                ).build()
                INSTANCE = instance

                instance
            }
        }
    }
}
