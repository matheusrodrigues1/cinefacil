package com.example.cinefacil.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.cinefacil.domain.Filme


//como o aplicativo cria e acessa o banco?
@Database(
    version = 1,
    entities = [Filme::class]
)

abstract class DatabaseHelper : RoomDatabase() {

    // List DAOs
    abstract fun filmeDao(): FilmeDao

    // Database Connection
    companion object {
        fun getInstance(context: Context): DatabaseHelper {
            return Room.databaseBuilder(
                context,
                DatabaseHelper::class.java,
                "cinefacil.db"
            ).build()
        }
    }
}
