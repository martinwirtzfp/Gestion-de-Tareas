package com.example.gestiondetareas.viewmodel

import com.example.gestiondetareas.model.Tarea

data class TareaUiState(
    val tareas: List<Tarea> = emptyList(),
    val tareasPendientes: Int = 0
)

