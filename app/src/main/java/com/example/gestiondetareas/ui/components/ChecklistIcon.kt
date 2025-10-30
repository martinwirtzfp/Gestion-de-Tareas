package com.example.gestiondetareas.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ChecklistIcon(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    backgroundColor: Color = Color.White,
    iconColor: Color = Color(0xFF1976D2) // Azul
) {
    Canvas(modifier = modifier.size(width = size * 0.85f, height = size * 1.15f)) {
        val width = this.size.width
        val height = this.size.height
        val padding = width * 0.15f

        // Fondo blanco con bordes redondeados
        drawRoundRect(
            color = backgroundColor,
            topLeft = Offset(padding, padding),
            size = Size(width - padding * 2, height - padding * 2),
            cornerRadius = CornerRadius(width * 0.15f, width * 0.15f)
        )

        // Borde del rectángulo
        drawRoundRect(
            color = iconColor,
            topLeft = Offset(padding, padding),
            size = Size(width - padding * 2, height - padding * 2),
            cornerRadius = CornerRadius(width * 0.15f, width * 0.15f),
            style = Stroke(width = width * 0.05f)
        )

        val contentPadding = padding * 2.2f
        val lineSpacing = (height - contentPadding * 2) / 4.5f
        val checkSize = width * 0.08f
        val lineStartX = contentPadding + checkSize * 2
        val lineEndX = width - contentPadding

        // Cuatro líneas con marcas de verificación
        val y1 = contentPadding + lineSpacing * 0.5f
        drawCheckmark(
            color = iconColor,
            center = Offset(contentPadding + checkSize, y1),
            size = checkSize
        )
        drawLine(
            color = iconColor,
            start = Offset(lineStartX, y1),
            end = Offset(lineEndX, y1),
            strokeWidth = width * 0.04f
        )

        val y2 = y1 + lineSpacing
        drawCheckmark(
            color = iconColor,
            center = Offset(contentPadding + checkSize, y2),
            size = checkSize
        )
        drawLine(
            color = iconColor,
            start = Offset(lineStartX, y2),
            end = Offset(lineEndX, y2),
            strokeWidth = width * 0.04f
        )

        val y3 = y2 + lineSpacing
        drawCheckmark(
            color = iconColor,
            center = Offset(contentPadding + checkSize, y3),
            size = checkSize
        )
        drawLine(
            color = iconColor,
            start = Offset(lineStartX, y3),
            end = Offset(lineEndX, y3),
            strokeWidth = width * 0.04f
        )

        val y4 = y3 + lineSpacing
        drawCheckmark(
            color = iconColor,
            center = Offset(contentPadding + checkSize, y4),
            size = checkSize
        )
        drawLine(
            color = iconColor,
            start = Offset(lineStartX, y4),
            end = Offset(lineEndX, y4),
            strokeWidth = width * 0.04f
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawCheckmark(
    color: Color,
    center: Offset,
    size: Float
) {
    val path = Path().apply {
        moveTo(center.x - size * 0.5f, center.y)
        lineTo(center.x - size * 0.1f, center.y + size * 0.5f)
        lineTo(center.x + size * 0.6f, center.y - size * 0.5f)
    }
    drawPath(
        path = path,
        color = color,
        style = Stroke(width = size * 0.4f)
    )
}

@Preview(showBackground = true)
@Composable
fun ChecklistIconPreview() {
    ChecklistIcon()
}




