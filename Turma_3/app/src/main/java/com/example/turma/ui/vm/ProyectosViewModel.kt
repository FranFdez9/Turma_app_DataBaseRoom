package com.example.turma.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.turma.data.Proyecto
import com.example.turma.data.repositorio.RepositorioProyectos
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProyectosViewModel(private val repo: RepositorioProyectos) : ViewModel() {

    val proyectos: StateFlow<List<Proyecto>> = repo.proyectos.stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5000), emptyList())



    fun crearProyecto(area: String, objetivo: String, alCrear: (Int) -> Unit) {
        viewModelScope.launch {
            val id = repo.crearProyecto(area, objetivo)
            alCrear(id)
        }
    }
    fun actualizarProyecto(idProyecto: Int, area: String, objetivo: String) {
        viewModelScope.launch {
            repo.actualizarProyecto(idProyecto, area, objetivo)
        }
    }

    fun eliminarProyecto(idProyecto: Int) {
        viewModelScope.launch {
            repo.eliminarProyecto(idProyecto)
        }
    }

    suspend fun obtenerProyecto(idProyecto: Int): Proyecto? =
       repo.obtenerProyecto(idProyecto)

    fun añadirTarea(idProyecto: Int, nombreTarea: String) {
        viewModelScope.launch {
            repo.añadirTarea(idProyecto,nombreTarea)
        }
    }

    fun cambiarTareaCompletada(idProyecto: Int, indiceTarea: Int, completada: Boolean) {
        viewModelScope.launch {
            repo.cambiarTareaCompletada(idProyecto,indiceTarea,completada)
        }
    }

}
