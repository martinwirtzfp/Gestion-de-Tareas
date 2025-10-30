package com.example.gestiondetareas.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gestiondetareas.model.Tarea
import com.example.gestiondetareas.ui.theme.GestionDeTareasTheme

@Composable
fun TareasList(
    tareas: List<Tarea>,
    onTareaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tareas, key = { it.id }) { tarea ->
            TareaCard(
                tarea = tarea,
                onTareaClick = onTareaClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TareasListPreview() {
    GestionDeTareasTheme {
        TareasList(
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
                )
            ),
            onTareaClick = {}
        )
    }
}

