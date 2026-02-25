package com.example.turma.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.turma.data.Proyecto
import kotlinx.coroutines.flow.Flow


@Dao
interface ProyectoDao {
    @Query("SELECT * FROM proyectos")
    fun obtenerTodos(): Flow<List<Proyecto>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(proyecto: Proyecto)

    @Update
    suspend fun actualizar(proyecto: Proyecto)

    @Delete
    suspend fun eliminar(proyecto: Proyecto)

    @Query("SELECT * FROM proyectos WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Proyecto?

    @Query("SELECT MAX(id) FROM proyectos")
    suspend fun obtenerMaxId(): Int?

}