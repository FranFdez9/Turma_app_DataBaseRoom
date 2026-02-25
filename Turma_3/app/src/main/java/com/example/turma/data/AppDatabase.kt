package com.example.turma.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.turma.data.dao.ProyectoDao

// Le decimos a Room que las tablas existen.
@Database(entities = [Proyecto::class], version = 1, exportSchema = false)
@TypeConverters(Convertidores::class) //Conecta los conversores que creamos.
abstract class AppDatabase : RoomDatabase() {
    abstract fun proyectoDao(): ProyectoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) { // garantiza que solo exista una única base de datos en toda la app.
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "turma_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}