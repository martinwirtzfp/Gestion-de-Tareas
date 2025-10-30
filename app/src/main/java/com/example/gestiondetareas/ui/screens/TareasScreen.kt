package com.example.gestiondetareas.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.gestiondetareas.model.Tarea
import com.example.gestiondetareas.ui.components.CabeceraApp
import com.example.gestiondetareas.ui.components.TareasList
import com.example.gestiondetareas.ui.theme.GestionDeTareasTheme
import com.example.gestiondetareas.viewmodel.TareaViewModel

@Composable
fun TareasScreen(
    modifier: Modifier = Modifier,
    tareaViewModel: TareaViewModel = remember { TareaViewModel() }
) {
    val uiState by tareaViewModel.uiState.collectAsState()

    TareasScreenContent(
        tareas = uiState.tareas,
        tareasPendientes = uiState.tareasPendientes,
        onTareaClick = { tareaId ->
            tareaViewModel.cambiarEstadoTarea(tareaId)
        },
        modifier = modifier
    )
}

@Composable
fun TareasScreenContent(
    tareas: List<Tarea>,
    tareasPendientes: Int,
    onTareaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        CabeceraApp(tareasPendientes = tareasPendientes)
        TareasList(
            tareas = tareas,
            onTareaClick = onTareaClick
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TareasScreenPreview() {
    GestionDeTareasTheme {
        TareasScreenContent(
            tareas = listOf(
                Tarea(
                    id = 1,
                    tarea = "Haz algo bueno por alguien que te importa",
                    descripcion = "Dedica un momento a demostrar tu aprecio hacia alguien especial.",
                    completado = false,
                    fechaTope = "19/12/2026"
                ),
                Tarea(
                    id = 2,
                    tarea = "Memorizar un poema",
                    descripcion = "Escoge un poema que te inspire o emocione y apréndelo de memoria.",
                    completado = true,
                    fechaTope = "05/04/2025"
                ),
                Tarea(
                    id = 3,
                    tarea = "Ver una película clásica",
                    descripcion = "Elige una película considerada un clásico del cine.",
                    completado = false,
                    fechaTope = "02/11/2024"
                )
            ),
            tareasPendientes = 2,
            onTareaClick = {}
        )
    }
}

