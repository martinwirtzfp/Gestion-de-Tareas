package com.example.gestiondetareas.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gestiondetareas.data.DataSource
import com.example.gestiondetareas.model.Tarea
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TareaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TareaUiState())
    val uiState: StateFlow<TareaUiState> = _uiState.asStateFlow()

    init {
        cargarTareas()
    }

    private fun cargarTareas() {
        val tareas = DataSource.getTareas()
        _uiState.update { currentState ->
            currentState.copy(
                tareas = tareas,
                tareasPendientes = calcularTareasPendientes(tareas)
            )
        }
    }

    fun cambiarEstadoTarea(tareaId: Int) {
        _uiState.update { currentState ->
            val tareasActualizadas = currentState.tareas.map { tarea ->
                if (tarea.id == tareaId) {
                    tarea.copy(completado = !tarea.completado)
                } else {
                    tarea
                }
            }
            currentState.copy(
                tareas = tareasActualizadas,
                tareasPendientes = calcularTareasPendientes(tareasActualizadas)
            )
        }
    }

    private fun calcularTareasPendientes(tareas: List<Tarea>): Int {
        return tareas.count { !it.completado }
    }
}

