package com.example.turma.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "proyectos")
data class Proyecto(
    @PrimaryKey
    val id: Int,
    val area: String,
    val objetivo: String,
    val situacion: SituacionProyecto = SituacionProyecto.PENDIENTE,
    val tareas: List<Tarea> = emptyList()
)
