package com.example.turma.ui.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.turma.R
import com.example.turma.ui.vm.ProyectosViewModel

@Composable
fun PantallaDetProyInfo(
    idProyecto:Int,
    alGuardar: (Int) -> Unit,
    vm: ProyectosViewModel,
    modifier: Modifier = Modifier
) {
    var area by remember { mutableStateOf("") }
    var objetivo by remember { mutableStateOf("") }

    val esEdicion = idProyecto != -1

    // Precarga en modo edición (solo cuando cambia el id)
    LaunchedEffect(idProyecto) {
        if (esEdicion) {
            val proyecto = vm.obtenerProyecto(idProyecto)
            if (proyecto != null) {
                area = proyecto.area
                objetivo = proyecto.objetivo
            }
        } else {
            area = ""
            objetivo = ""
        }
    }



    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (esEdicion) "Editar proyecto" else "Nuevo proyecto",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = if (esEdicion) {
                "${stringResource(id = R.string.etiqueta_id)} $idProyecto"
            } else {
                "${stringResource(id = R.string.etiqueta_id)} (se asignará al guardar)"
            },
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = area,
            onValueChange = { area = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Área") }
        )
        OutlinedTextField(
            value = objetivo,
            onValueChange = { objetivo = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Objetivo") }
        )

        Button(
            onClick = {
                val areaOk = area.trim()
                val objetivoOk = objetivo.trim()

                if (esEdicion) {
                    vm.actualizarProyecto(idProyecto, areaOk, objetivoOk)
                    alGuardar(idProyecto)
                } else {
                    vm.crearProyecto(areaOk, objetivoOk) { idNuevo ->
                        alGuardar(idNuevo)
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar y continuar")
        }
    }
}


