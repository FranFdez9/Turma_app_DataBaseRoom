package com.example.turma.data.repositorio

import com.example.turma.data.AppDatabase
import com.example.turma.data.Proyecto
import com.example.turma.data.SituacionProyecto
import com.example.turma.data.Tarea
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class RepositorioProyectos (db : AppDatabase) {

    private val dao = db.proyectoDao()

    val proyectos: Flow<List<Proyecto>> = dao.obtenerTodos()

    suspend fun crearProyecto(area: String, objetivo: String): Int {
        val nuevoId = (dao.obtenerMaxId() ?: 0) + 1
        dao.insertar(Proyecto(id = nuevoId, area = area, objetivo = objetivo))
        return nuevoId
    }

    suspend fun actualizarProyecto(idProyecto: Int, area: String, objetivo: String) {
        val proyecto = dao.obtenerPorId(idProyecto) ?: return
        dao.actualizar(proyecto.copy(area = area, objetivo = objetivo))
    }

    suspend fun eliminarProyecto(idProyecto: Int) {
        val proyecto = dao.obtenerPorId(idProyecto) ?: return
        dao.eliminar(proyecto)
    }

    suspend fun obtenerProyecto(idProyecto: Int): Proyecto? =
        dao.obtenerPorId(idProyecto)

    suspend fun añadirTarea(idProyecto: Int, nombreTarea: String) {
        val nombreOk = nombreTarea.trim()
        if (nombreOk.isEmpty()) return
        val proyecto = dao.obtenerPorId(idProyecto) ?: return
        val tareasNuevas = proyecto.tareas + Tarea(nombre = nombreOk)
        dao.actualizar(proyecto.copy(
            tareas = tareasNuevas,
            situacion = calcularSituacion(tareasNuevas)
        ))
    }

    suspend fun cambiarTareaCompletada(idProyecto: Int, indiceTarea: Int, completada: Boolean) {
        val proyecto = dao.obtenerPorId(idProyecto) ?: return
        if (indiceTarea !in proyecto.tareas.indices) return
        val tareasNuevas = proyecto.tareas.mapIndexed { i, t ->
            if (i == indiceTarea) t.copy(completada = completada) else t
        }
        dao.actualizar(proyecto.copy(
            tareas = tareasNuevas,
            situacion = calcularSituacion(tareasNuevas)
        ))
    }
    //////////////////////////////////// AUXILIAR ////////////////////////////////
    private fun calcularSituacion(tareas: List<Tarea>): SituacionProyecto {
        if (tareas.isEmpty()) return SituacionProyecto.PENDIENTE
        val completadas = tareas.count { it.completada }
        return when {
            completadas == 0 -> SituacionProyecto.PENDIENTE
            completadas == tareas.size -> SituacionProyecto.FINALIZADO
            else -> SituacionProyecto.INICIADO
        }
    }
}
