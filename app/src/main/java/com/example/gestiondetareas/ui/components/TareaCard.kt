package com.example.gestiondetareas.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestiondetareas.model.Tarea
import com.example.gestiondetareas.ui.theme.GestionDeTareasTheme

@Composable
fun TareaCard(
    tarea: Tarea,
    onTareaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onTareaClick(tarea.id) },
        colors = CardDefaults.cardColors(
            containerColor = if (tarea.completado) {
                Color(0xFFE8EAF6) // Azul muy claro/lavanda
            } else {
                Color(0xFFFFF3E0) // Naranja muy claro
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = tarea.tarea,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF37474F)
            )

            Text(
                text = tarea.descripcion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF546E7A),
                lineHeight = 20.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Fecha tope",
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFF546E7A)
                    )
                    Text(
                        text = "Fecha tope: ${tarea.fechaTope}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF546E7A),
                        fontSize = 12.sp
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (tarea.completado) {
                            Icons.Default.CheckCircle
                        } else {
                            Icons.Default.Close
                        },
                        contentDescription = if (tarea.completado) "Completada" else "Pendiente",
                        modifier = Modifier.size(20.dp),
                        tint = if (tarea.completado) {
                            Color(0xFF4CAF50) // Verde
                        } else {
                            Color(0xFFF44336) // Rojo
                        }
                    )
                    Text(
                        text = if (tarea.completado) "Completada" else "Pendiente",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = if (tarea.completado) {
                            Color(0xFF4CAF50) // Verde
                        } else {
                            Color(0xFFF44336) // Rojo
                        },
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TareaCardPendientePreview() {
    GestionDeTareasTheme {
        TareaCard(
            tarea = Tarea(
                id = 1,
                tarea = "Planifica las vacaciones que siempre has querido tomar",
                descripcion = "Investiga destinos, presupuestos y actividades para las vacaciones de tus sueños. Planificar con anticipación aumenta la motivación, reduce el estrés y convierte tus aspiraciones en metas alcanzables que te llenan de ilusión y propósito.",
                completado = false,
                fechaTope = "21/03/2024"
            ),
            onTareaClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TareaCardCompletadaPreview() {
    GestionDeTareasTheme {
        TareaCard(
            tarea = Tarea(
                id = 2,
                tarea = "Organizar la despensa",
                descripcion = "Dedica tiempo a limpiar y reorganizar tu despensa. Clasifica alimentos, desecha lo caducado y optimiza el espacio. Este hábito mejora el orden doméstico, facilita la cocina diaria y fomenta una vida más práctica y organizada continuamente.",
                completado = true,
                fechaTope = "30/12/2025"
            ),
            onTareaClick = {}
        )
    }
}

