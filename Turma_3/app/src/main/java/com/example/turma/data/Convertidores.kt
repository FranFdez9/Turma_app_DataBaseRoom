package com.example.turma.data

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Convertidores {

    // Lo que hacemos aqui es conveertir la lista de tareas en  texto JSON basicamente.

    private val gson = Gson()

    @TypeConverter
    fun tareasAJson(tareas: List<Tarea>): String = gson.toJson(tareas)


    @TypeConverter
    fun jsonATareas(json: String): List<Tarea> {
        val tipo = object : TypeToken<List<Tarea>>() {}.type
        return gson.fromJson(json, tipo)
    }
    // Obtenemos el texto con el nombre del enum.
    @TypeConverter
    fun situacionAString(situacion: SituacionProyecto): String =
        situacion.name

    @TypeConverter
    fun stringASituacion(valor: String): SituacionProyecto =
        SituacionProyecto.valueOf(valor)
}
