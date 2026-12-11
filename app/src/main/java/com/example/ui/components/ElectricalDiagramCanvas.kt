package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.learning.DiagramType
import com.example.ui.theme.BhelTheme
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun ElectricalDiagramCard(
    diagramType: DiagramType,
    caption: String,
    modifier: Modifier = Modifier
) {
    if (diagramType == DiagramType.NONE) return

    val ext = BhelTheme.extendedColors
    val primaryLine = MaterialTheme.colorScheme.onSurface
    val accentTeal = ext.tealAccent
    val accentAmber = ext.warning
    val mutedLine = MaterialTheme.colorScheme.outline
    val surfaceFill = ext.formulaSurface

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = surfaceFill,
        border = BorderStroke(1.dp, ext.cardBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "SCHEMATIC DIAGRAM",
                style = MaterialTheme.typography.labelSmall,
                color = accentTeal
            )
            Spacer(modifier = Modifier.height(8.dp))
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .semantics { contentDescription = caption }
            ) {
                drawElectricalDiagram(
                    type = diagramType,
                    primary = primaryLine,
                    teal = accentTeal,
                    amber = accentAmber,
                    muted = mutedLine
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = caption,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun DrawScope.drawElectricalDiagram(
    type: DiagramType,
    primary: Color,
    teal: Color,
    amber: Color,
    muted: Color
) {
    val w = size.width
    val h = size.height
    val stroke = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
    val thin = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
    val dashed = Stroke(
        width = 1.5.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
    )

    when (type) {
        DiagramType.OHM_DC_CIRCUIT -> {
            val left = w * 0.16f
            val right = w * 0.84f
            val top = h * 0.22f
            val bottom = h * 0.78f
            // Loop wires
            drawLine(primary, Offset(left, top), Offset(w * 0.38f, top), strokeWidth = stroke.width)
            drawResistorZigzag(Offset(w * 0.38f, top), Offset(w * 0.62f, top), teal, stroke.width)
            drawLine(primary, Offset(w * 0.62f, top), Offset(right, top), strokeWidth = stroke.width)
            drawLine(primary, Offset(right, top), Offset(right, bottom), strokeWidth = stroke.width)
            drawLine(primary, Offset(right, bottom), Offset(left, bottom), strokeWidth = stroke.width)
            drawLine(primary, Offset(left, bottom), Offset(left, h * 0.57f), strokeWidth = stroke.width)
            drawLine(primary, Offset(left, h * 0.43f), Offset(left, top), strokeWidth = stroke.width)
            // Battery plates on left
            drawLine(amber, Offset(left - 18f, h * 0.43f), Offset(left + 18f, h * 0.43f), strokeWidth = 3.5.dp.toPx())
            drawLine(primary, Offset(left - 10f, h * 0.57f), Offset(left + 10f, h * 0.57f), strokeWidth = 2.5.dp.toPx())
            // Current direction arrow on top-right
            drawLine(amber, Offset(w * 0.70f, top - 12f), Offset(w * 0.78f, top - 12f), strokeWidth = 2.5.dp.toPx())
            drawCircle(teal, radius = 5.dp.toPx(), center = Offset(right, h * 0.50f))
        }

        DiagramType.RLC_AC_PHASOR -> {
            // Left half: Series R-L-C
            val y = h * 0.50f
            drawCircle(amber, radius = 14.dp.toPx(), center = Offset(w * 0.10f, y), style = stroke)
            drawLine(primary, Offset(w * 0.10f + 14.dp.toPx(), y), Offset(w * 0.22f, y), strokeWidth = stroke.width)
            drawResistorZigzag(Offset(w * 0.22f, y), Offset(w * 0.35f, y), primary, stroke.width)
            // Inductor bumps
            for (i in 0..2) {
                val x0 = w * (0.37f + i * 0.045f)
                drawArc(
                    color = teal,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(x0, y - 10.dp.toPx()),
                    size = Size(w * 0.045f, 20.dp.toPx()),
                    style = stroke
                )
            }
            // Capacitor plates
            drawLine(primary, Offset(w * 0.505f, y), Offset(w * 0.54f, y), strokeWidth = stroke.width)
            drawLine(amber, Offset(w * 0.54f, y - 14.dp.toPx()), Offset(w * 0.54f, y + 14.dp.toPx()), strokeWidth = stroke.width)
            drawLine(amber, Offset(w * 0.57f, y - 14.dp.toPx()), Offset(w * 0.57f, y + 14.dp.toPx()), strokeWidth = stroke.width)
            // Right half: Impedance triangle (R, X, Z)
            val ox = w * 0.68f
            val oy = h * 0.76f
            val rx = w * 0.90f
            val ty = h * 0.24f
            drawLine(primary, Offset(ox, oy), Offset(rx, oy), strokeWidth = stroke.width)
            drawLine(amber, Offset(rx, oy), Offset(rx, ty), strokeWidth = stroke.width)
            drawLine(teal, Offset(ox, oy), Offset(rx, ty), strokeWidth = 3.dp.toPx())
        }

        DiagramType.MATERIALS_BANDS -> {
            val cols = listOf(w * 0.18f, w * 0.50f, w * 0.82f)
            val bw = w * 0.20f
            // Conductor (overlapping bands)
            drawRoundRect(teal.copy(alpha = 0.28f), Offset(cols[0] - bw / 2, h * 0.24f), Size(bw, h * 0.34f), CornerRadius(8f))
            drawRoundRect(amber.copy(alpha = 0.28f), Offset(cols[0] - bw / 2, h * 0.44f), Size(bw, h * 0.34f), CornerRadius(8f))
            drawRoundRect(teal, Offset(cols[0] - bw / 2, h * 0.24f), Size(bw, h * 0.34f), CornerRadius(8f), style = thin)
            // Semiconductor (small gap ~1.1 eV)
            drawRoundRect(teal.copy(alpha = 0.25f), Offset(cols[1] - bw / 2, h * 0.18f), Size(bw, h * 0.26f), CornerRadius(8f))
            drawRoundRect(primary.copy(alpha = 0.18f), Offset(cols[1] - bw / 2, h * 0.56f), Size(bw, h * 0.26f), CornerRadius(8f))
            drawLine(amber, Offset(cols[1], h * 0.45f), Offset(cols[1], h * 0.55f), strokeWidth = 2.dp.toPx())
            // Insulator (wide gap > 5 eV)
            drawRoundRect(teal.copy(alpha = 0.22f), Offset(cols[2] - bw / 2, h * 0.12f), Size(bw, h * 0.18f), CornerRadius(8f))
            drawRoundRect(primary.copy(alpha = 0.18f), Offset(cols[2] - bw / 2, h * 0.70f), Size(bw, h * 0.18f), CornerRadius(8f))
            drawLine(amber, Offset(cols[2], h * 0.32f), Offset(cols[2], h * 0.68f), strokeWidth = 2.dp.toPx())
        }

        DiagramType.DIODE_BJT_OPAMP -> {
            // Left: Diode symbol
            val dy = h * 0.50f
            drawLine(primary, Offset(w * 0.08f, dy), Offset(w * 0.18f, dy), strokeWidth = stroke.width)
            val tri = Path().apply {
                moveTo(w * 0.18f, dy - 14.dp.toPx())
                lineTo(w * 0.18f, dy + 14.dp.toPx())
                lineTo(w * 0.28f, dy)
                close()
            }
            drawPath(tri, teal, style = stroke)
            drawLine(amber, Offset(w * 0.28f, dy - 14.dp.toPx()), Offset(w * 0.28f, dy + 14.dp.toPx()), strokeWidth = stroke.width)
            drawLine(primary, Offset(w * 0.28f, dy), Offset(w * 0.38f, dy), strokeWidth = stroke.width)
            // Right: Inverting Op-Amp with Rf feedback
            val opTri = Path().apply {
                moveTo(w * 0.56f, h * 0.30f)
                lineTo(w * 0.56f, h * 0.74f)
                lineTo(w * 0.78f, h * 0.52f)
                close()
            }
            drawPath(opTri, primary, style = stroke)
            drawResistorZigzag(Offset(w * 0.44f, h * 0.42f), Offset(w * 0.56f, h * 0.42f), teal, stroke.width)
            drawLine(primary, Offset(w * 0.78f, h * 0.52f), Offset(w * 0.90f, h * 0.52f), strokeWidth = stroke.width)
            // Feedback Rf path
            drawLine(amber, Offset(w * 0.54f, h * 0.42f), Offset(w * 0.54f, h * 0.18f), strokeWidth = thin.width)
            drawResistorZigzag(Offset(w * 0.54f, h * 0.18f), Offset(w * 0.84f, h * 0.18f), amber, thin.width)
            drawLine(amber, Offset(w * 0.84f, h * 0.18f), Offset(w * 0.84f, h * 0.52f), strokeWidth = thin.width)
        }

        DiagramType.MEASUREMENT_BRIDGE -> {
            val top = Offset(w * 0.50f, h * 0.14f)
            val right = Offset(w * 0.74f, h * 0.50f)
            val bottom = Offset(w * 0.50f, h * 0.86f)
            val left = Offset(w * 0.26f, h * 0.50f)
            drawLine(primary, top, right, strokeWidth = stroke.width)
            drawLine(primary, right, bottom, strokeWidth = stroke.width)
            drawLine(primary, bottom, left, strokeWidth = stroke.width)
            drawLine(primary, left, top, strokeWidth = stroke.width)
            // Detector across left-right
            drawLine(teal, left, right, strokeWidth = thin.width)
            drawCircle(teal, radius = 14.dp.toPx(), center = Offset(w * 0.50f, h * 0.50f), style = stroke)
            // Nodes
            listOf(top, right, bottom, left).forEach {
                drawCircle(amber, radius = 4.5.dp.toPx(), center = it)
            }
        }

        DiagramType.TRANSFORMER_CORE -> {
            // Magnetic core frame
            drawRoundRect(muted.copy(alpha = 0.25f), Offset(w * 0.26f, h * 0.16f), Size(w * 0.48f, h * 0.68f), CornerRadius(10f))
            drawRoundRect(primary, Offset(w * 0.26f, h * 0.16f), Size(w * 0.48f, h * 0.68f), CornerRadius(10f), style = stroke)
            drawRoundRect(Color.Transparent, Offset(w * 0.36f, h * 0.30f), Size(w * 0.28f, h * 0.40f), CornerRadius(6f))
            drawRoundRect(primary, Offset(w * 0.36f, h * 0.30f), Size(w * 0.28f, h * 0.40f), CornerRadius(6f), style = thin)
            // Dashed magnetic flux loop
            drawRoundRect(amber, Offset(w * 0.31f, h * 0.23f), Size(w * 0.38f, h * 0.54f), CornerRadius(8f), style = dashed)
            // Primary coils (left) & Secondary coils (right)
            for (i in 0..3) {
                val cy = h * (0.28f + i * 0.12f)
                drawLine(teal, Offset(w * 0.20f, cy), Offset(w * 0.32f, cy), strokeWidth = 3.dp.toPx())
                drawLine(teal, Offset(w * 0.68f, cy), Offset(w * 0.80f, cy), strokeWidth = 3.dp.toPx())
            }
        }

        DiagramType.INDUCTION_MOTOR_SLIP -> {
            // Torque vs Slip axes
            val ox = w * 0.14f
            val oy = h * 0.82f
            val ex = w * 0.88f
            val ty = h * 0.16f
            drawLine(primary, Offset(ox, oy), Offset(ex, oy), strokeWidth = stroke.width)
            drawLine(primary, Offset(ox, oy), Offset(ox, ty), strokeWidth = stroke.width)
            // Torque-slip curve (s = 0 at ox -> peak at sm -> Tst at s = 1)
            val curve = Path().apply {
                moveTo(ox, oy)
                cubicTo(
                    w * 0.22f, h * 0.20f,
                    w * 0.32f, h * 0.18f,
                    w * 0.42f, h * 0.26f
                )
                cubicTo(
                    w * 0.56f, h * 0.40f,
                    w * 0.72f, h * 0.54f,
                    ex, h * 0.60f
                )
            }
            drawPath(curve, teal, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
            // Tmax marker
            drawLine(amber, Offset(w * 0.33f, oy), Offset(w * 0.33f, h * 0.22f), strokeWidth = thin.width)
            drawCircle(amber, radius = 5.dp.toPx(), center = Offset(w * 0.33f, h * 0.22f))
        }

        DiagramType.SYNC_DC_MACHINE -> {
            val c = Offset(w * 0.50f, h * 0.50f)
            val rOuter = minOf(w, h) * 0.40f
            val rInner = minOf(w, h) * 0.22f
            drawCircle(primary, radius = rOuter, center = c, style = stroke)
            drawCircle(teal.copy(alpha = 0.22f), radius = rInner, center = c)
            drawCircle(teal, radius = rInner, center = c, style = stroke)
            // Field poles N & S
            drawRect(amber.copy(alpha = 0.3f), Offset(c.x - rOuter, c.y - 16.dp.toPx()), Size(18.dp.toPx(), 32.dp.toPx()))
            drawRect(amber.copy(alpha = 0.3f), Offset(c.x + rOuter - 18.dp.toPx(), c.y - 16.dp.toPx()), Size(18.dp.toPx(), 32.dp.toPx()))
            drawCircle(primary, radius = 4.dp.toPx(), center = c)
        }

        DiagramType.WIRING_DESIGN -> {
            // Two-way staircase switch wiring schematic
            val yTop = h * 0.28f
            val yBot = h * 0.72f
            drawLine(amber, Offset(w * 0.10f, h * 0.50f), Offset(w * 0.24f, h * 0.50f), strokeWidth = stroke.width)
            drawLine(teal, Offset(w * 0.24f, h * 0.50f), Offset(w * 0.32f, yTop), strokeWidth = stroke.width)
            drawLine(primary, Offset(w * 0.32f, yTop), Offset(w * 0.62f, yTop), strokeWidth = thin.width)
            drawLine(primary, Offset(w * 0.32f, yBot), Offset(w * 0.62f, yBot), strokeWidth = thin.width)
            drawLine(teal, Offset(w * 0.62f, yTop), Offset(w * 0.70f, h * 0.50f), strokeWidth = stroke.width)
            drawLine(primary, Offset(w * 0.70f, h * 0.50f), Offset(w * 0.80f, h * 0.50f), strokeWidth = stroke.width)
            // Lamp circle
            drawCircle(amber, radius = 14.dp.toPx(), center = Offset(w * 0.86f, h * 0.50f), style = stroke)
        }

        DiagramType.POWER_PLANT_FLOW -> {
            val boxes = listOf(w * 0.06f, w * 0.30f, w * 0.54f, w * 0.78f)
            val bw = w * 0.17f
            val bh = h * 0.40f
            val top = h * 0.30f
            boxes.forEachIndexed { idx, bx ->
                val color = if (idx % 2 == 0) primary else teal
                drawRoundRect(color.copy(alpha = 0.16f), Offset(bx, top), Size(bw, bh), CornerRadius(10f))
                drawRoundRect(color, Offset(bx, top), Size(bw, bh), CornerRadius(10f), style = thin)
                if (idx < boxes.lastIndex) {
                    drawLine(
                        amber,
                        Offset(bx + bw, h * 0.50f),
                        Offset(boxes[idx + 1], h * 0.50f),
                        strokeWidth = stroke.width
                    )
                }
            }
        }

        DiagramType.TRANSMISSION_LINE -> {
            // Nominal-pi model: shunt Y/2 at both ends, series Z in middle
            val yTop = h * 0.28f
            val yBot = h * 0.76f
            drawLine(primary, Offset(w * 0.10f, yTop), Offset(w * 0.34f, yTop), strokeWidth = stroke.width)
            drawResistorZigzag(Offset(w * 0.34f, yTop), Offset(w * 0.66f, yTop), teal, stroke.width)
            drawLine(primary, Offset(w * 0.66f, yTop), Offset(w * 0.90f, yTop), strokeWidth = stroke.width)
            drawLine(primary, Offset(w * 0.10f, yBot), Offset(w * 0.90f, yBot), strokeWidth = thin.width)
            // Shunt capacitance legs
            listOf(w * 0.24f, w * 0.76f).forEach { sx ->
                drawLine(amber, Offset(sx, yTop), Offset(sx, h * 0.48f), strokeWidth = thin.width)
                drawLine(amber, Offset(sx - 12f, h * 0.48f), Offset(sx + 12f, h * 0.48f), strokeWidth = stroke.width)
                drawLine(amber, Offset(sx - 12f, h * 0.56f), Offset(sx + 12f, h * 0.56f), strokeWidth = stroke.width)
                drawLine(amber, Offset(sx, h * 0.56f), Offset(sx, yBot), strokeWidth = thin.width)
            }
        }

        DiagramType.PROTECTION_RELAY -> {
            // Power bus + CB + CT + Relay box
            val yBus = h * 0.28f
            drawLine(primary, Offset(w * 0.08f, yBus), Offset(w * 0.92f, yBus), strokeWidth = 3.dp.toPx())
            // CB block
            drawRoundRect(amber.copy(alpha = 0.25f), Offset(w * 0.28f, yBus - 14.dp.toPx()), Size(w * 0.16f, 28.dp.toPx()), CornerRadius(6f))
            drawRoundRect(amber, Offset(w * 0.28f, yBus - 14.dp.toPx()), Size(w * 0.16f, 28.dp.toPx()), CornerRadius(6f), style = thin)
            // CT ring
            drawCircle(teal, radius = 12.dp.toPx(), center = Offset(w * 0.68f, yBus), style = stroke)
            // Relay coil below CT
            drawLine(teal, Offset(w * 0.68f, yBus + 12.dp.toPx()), Offset(w * 0.68f, h * 0.62f), strokeWidth = thin.width)
            drawRoundRect(teal.copy(alpha = 0.20f), Offset(w * 0.56f, h * 0.62f), Size(w * 0.24f, h * 0.24f), CornerRadius(8f))
            drawRoundRect(teal, Offset(w * 0.56f, h * 0.62f), Size(w * 0.24f, h * 0.24f), CornerRadius(8f), style = thin)
            // Trip signal dashed line from relay to CB
            drawLine(amber, Offset(w * 0.56f, h * 0.74f), Offset(w * 0.36f, h * 0.74f), strokeWidth = thin.width)
            drawLine(amber, Offset(w * 0.36f, h * 0.74f), Offset(w * 0.36f, yBus + 14.dp.toPx()), strokeWidth = thin.width)
        }

        DiagramType.POWER_ELECTRONICS_SCR -> {
            // Sine half-cycle with firing delay alpha shaded
            val ox = w * 0.10f
            val oy = h * 0.76f
            val span = w * 0.80f
            drawLine(primary, Offset(ox, oy), Offset(ox + span, oy), strokeWidth = thin.width)
            val fullSine = Path()
            val conducted = Path()
            val steps = 60
            for (i in 0..steps) {
                val t = i.toFloat() / steps
                val px = ox + t * span
                val py = oy - (sin(t * PI).toFloat() * h * 0.56f)
                if (i == 0) fullSine.moveTo(px, py) else fullSine.lineTo(px, py)
                if (t >= 0.33f) {
                    if (conducted.isEmpty) {
                        conducted.moveTo(px, oy)
                        conducted.lineTo(px, py)
                    } else {
                        conducted.lineTo(px, py)
                    }
                }
            }
            drawPath(fullSine, muted, style = dashed)
            drawPath(conducted, teal, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
            drawLine(amber, Offset(ox + span * 0.33f, oy), Offset(ox + span * 0.33f, h * 0.22f), strokeWidth = thin.width)
        }

        DiagramType.TRACTION_OHE -> {
            // Overhead catenary + contact wire + pantograph + locomotive + rail
            drawLine(amber, Offset(w * 0.08f, h * 0.18f), Offset(w * 0.92f, h * 0.18f), strokeWidth = thin.width)
            drawLine(teal, Offset(w * 0.08f, h * 0.28f), Offset(w * 0.92f, h * 0.28f), strokeWidth = stroke.width)
            // Pantograph diamond
            val px = w * 0.50f
            drawLine(primary, Offset(px, h * 0.28f), Offset(px - 18f, h * 0.40f), strokeWidth = thin.width)
            drawLine(primary, Offset(px, h * 0.28f), Offset(px + 18f, h * 0.40f), strokeWidth = thin.width)
            drawLine(primary, Offset(px - 18f, h * 0.40f), Offset(px, h * 0.50f), strokeWidth = thin.width)
            drawLine(primary, Offset(px + 18f, h * 0.40f), Offset(px, h * 0.50f), strokeWidth = thin.width)
            // Locomotive body
            drawRoundRect(teal.copy(alpha = 0.22f), Offset(w * 0.28f, h * 0.50f), Size(w * 0.44f, h * 0.28f), CornerRadius(10f))
            drawRoundRect(primary, Offset(w * 0.28f, h * 0.50f), Size(w * 0.44f, h * 0.28f), CornerRadius(10f), style = stroke)
            // Return rail
            drawLine(primary, Offset(w * 0.08f, h * 0.84f), Offset(w * 0.92f, h * 0.84f), strokeWidth = 3.dp.toPx())
        }

        DiagramType.MICROPROCESSOR_8085 -> {
            // CPU box + Memory + I/O linked by Address/Data/Control buses
            val top = h * 0.16f
            val bh = h * 0.36f
            drawRoundRect(teal.copy(alpha = 0.22f), Offset(w * 0.08f, top), Size(w * 0.24f, bh), CornerRadius(10f))
            drawRoundRect(teal, Offset(w * 0.08f, top), Size(w * 0.24f, bh), CornerRadius(10f), style = stroke)
            drawRoundRect(primary.copy(alpha = 0.14f), Offset(w * 0.40f, top), Size(w * 0.22f, bh), CornerRadius(10f))
            drawRoundRect(primary, Offset(w * 0.40f, top), Size(w * 0.22f, bh), CornerRadius(10f), style = thin)
            drawRoundRect(amber.copy(alpha = 0.16f), Offset(w * 0.70f, top), Size(w * 0.22f, bh), CornerRadius(10f))
            drawRoundRect(amber, Offset(w * 0.70f, top), Size(w * 0.22f, bh), CornerRadius(10f), style = thin)
            // 3 horizontal system buses below
            val busYs = listOf(h * 0.66f, h * 0.76f, h * 0.86f)
            val busColors = listOf(primary, teal, amber)
            busYs.forEachIndexed { i, by ->
                drawLine(busColors[i], Offset(w * 0.08f, by), Offset(w * 0.92f, by), strokeWidth = 2.5.dp.toPx())
            }
            listOf(w * 0.20f, w * 0.51f, w * 0.81f).forEach { vx ->
                drawLine(muted, Offset(vx, top + bh), Offset(vx, h * 0.86f), strokeWidth = thin.width)
            }
        }

        DiagramType.VENN_LOGIC -> {
            val r = minOf(w, h) * 0.34f
            val cy = h * 0.52f
            drawCircle(teal.copy(alpha = 0.20f), radius = r, center = Offset(w * 0.40f, cy))
            drawCircle(teal, radius = r, center = Offset(w * 0.40f, cy), style = stroke)
            drawCircle(amber.copy(alpha = 0.20f), radius = r, center = Offset(w * 0.60f, cy))
            drawCircle(amber, radius = r, center = Offset(w * 0.60f, cy), style = stroke)
        }

        DiagramType.NONE -> Unit
    }
}

private fun DrawScope.drawResistorZigzag(
    start: Offset,
    end: Offset,
    color: Color,
    strokeWidth: Float
) {
    val path = Path()
    val segs = 6
    val dx = (end.x - start.x) / segs
    val amp = 10.dp.toPx()
    path.moveTo(start.x, start.y)
    for (i in 1 until segs) {
        val x = start.x + dx * i
        val y = start.y + if (i % 2 == 1) -amp else amp
        path.lineTo(x, y)
    }
    path.lineTo(end.x, end.y)
    drawPath(path, color, style = Stroke(width = strokeWidth, cap = StrokeCap.Round))
}
