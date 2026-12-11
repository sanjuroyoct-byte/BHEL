package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.analytics.DailyStudyBar
import com.example.data.analytics.MockTrendPoint
import com.example.data.model.PracticeQuestion
import com.example.ui.ActiveMistakeRetestSession
import com.example.ui.components.BhelCard
import com.example.ui.components.CircularProgressRing
import com.example.ui.components.MetricPillBadge
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily
import java.util.Locale
import kotlin.math.max

@Composable
fun DailyStudyHoursChartCard(
    bars: List<DailyStudyBar>,
    dailyTargetMinutes: Int,
    title: String = "Daily Study Hours (Last 7 Days)",
    onRequestLogStudy: (() -> Unit)? = null
) {
    val ext = BhelTheme.extendedColors
    val targetHours = (dailyTargetMinutes / 60f).coerceAtLeast(1f)
    val maxHours = max(targetHours, bars.maxOfOrNull { it.hoursStudied } ?: 0f).coerceAtLeast(2f)
    val totalMinutes = bars.sumOf { it.minutesStudied }

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = String.format(
                        Locale.US,
                        "7-day total: %.1f hrs · Daily target: %.0f hrs",
                        totalMinutes / 60f,
                        targetHours
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (onRequestLogStudy != null) {
                OutlinedButton(
                    onClick = onRequestLogStudy,
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("analytics_log_study_button")
                ) {
                    Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Log Study", style = MaterialTheme.typography.labelMedium)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (bars.isEmpty()) {
            Text(
                text = "No study sessions logged yet.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            val barActiveColor = ext.tealAccent
            val barGoalMetColor = ext.success
            val barEmptyColor = MaterialTheme.colorScheme.surfaceVariant
            val targetLineColor = ext.warning

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
            ) {
                val count = bars.size
                val slotWidth = size.width / count
                val barWidth = (slotWidth * 0.48f).coerceIn(14f, 44f)
                val chartHeight = size.height - 12f

                // Horizontal target dashed line
                val targetY = chartHeight - ((targetHours / maxHours) * chartHeight).coerceIn(0f, chartHeight)
                drawLine(
                    color = targetLineColor.copy(alpha = 0.7f),
                    start = Offset(0f, targetY),
                    end = Offset(size.width, targetY),
                    strokeWidth = 2.5f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
                )

                // Baseline
                drawLine(
                    color = barEmptyColor,
                    start = Offset(0f, chartHeight),
                    end = Offset(size.width, chartHeight),
                    strokeWidth = 2f
                )

                bars.forEachIndexed { idx, bar ->
                    val left = (idx * slotWidth) + ((slotWidth - barWidth) / 2f)
                    // Background track
                    drawRoundRect(
                        color = barEmptyColor.copy(alpha = 0.45f),
                        topLeft = Offset(left, 0f),
                        size = Size(barWidth, chartHeight),
                        cornerRadius = CornerRadius(10f, 10f)
                    )
                    if (bar.hoursStudied > 0f) {
                        val filledH = ((bar.hoursStudied / maxHours) * chartHeight).coerceAtLeast(8f)
                        drawRoundRect(
                            color = if (bar.hoursStudied >= targetHours) barGoalMetColor else barActiveColor,
                            topLeft = Offset(left, chartHeight - filledH),
                            size = Size(barWidth, filledH),
                            cornerRadius = CornerRadius(10f, 10f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                bars.forEach { bar ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (bar.minutesStudied > 0) String.format(Locale.US, "%.1fh", bar.hoursStudied) else "0h",
                            fontFamily = MonoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = if (bar.minutesStudied > 0) ext.tealAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = bar.shortLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            if (totalMinutes == 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Complete study planner tasks, run a focus timer, take a mock test, or tap 'Log Study' to record real study hours.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun MockScoreTrendChartCard(
    points: List<MockTrendPoint>,
    onOpenMockTab: () -> Unit
) {
    val ext = BhelTheme.extendedColors
    val primaryColor = MaterialTheme.colorScheme.primary

    BhelCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Mock Test Score Progression",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (points.isEmpty()) {
                        "Real mock test percentages plotted automatically after submission"
                    } else {
                        "${points.size} submitted test${if (points.size == 1) "" else "s"} · Latest: ${points.last().scorePercent}% (${String.format(Locale.US, "%.2f", points.last().netScore)}/${points.last().maxScore.toInt()})"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (points.isEmpty()) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Assessment,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "No Mock Scores Recorded Yet",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Your genuine score trend will appear here as soon as you submit your first timed test.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onOpenMockTab,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("analytics_go_mock_button")
                    ) {
                        Text("Take First Timed Test")
                    }
                }
            }
        } else {
            val lineColor = ext.tealAccent
            val gridColor = ext.cardBorder
            val negColor = ext.danger
            val displayPoints = points.takeLast(8)

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(148.dp)
            ) {
                val padX = 24f
                val padY = 16f
                val w = (size.width - padX * 2).coerceAtLeast(1f)
                val h = (size.height - padY * 2).coerceAtLeast(1f)

                val minPct = minOf(0f, displayPoints.minOf { it.scorePercent }.toFloat())
                val maxPct = 100f
                val span = (maxPct - minPct).coerceAtLeast(1f)

                fun yFor(pct: Float): Float = padY + h - (((pct - minPct) / span) * h)

                // Grid lines at 0%, 50%, 100%
                listOf(0f, 50f, 100f).forEach { level ->
                    val y = yFor(level)
                    drawLine(
                        color = gridColor,
                        start = Offset(padX, y),
                        end = Offset(size.width - padX, y),
                        strokeWidth = if (level == 0f) 2f else 1.2f
                    )
                }

                val coords = displayPoints.mapIndexed { idx, pt ->
                    val x = if (displayPoints.size == 1) {
                        padX + w / 2f
                    } else {
                        padX + (idx.toFloat() / (displayPoints.size - 1)) * w
                    }
                    Offset(x, yFor(pt.scorePercent.toFloat()))
                }

                if (coords.size >= 2) {
                    val areaPath = Path().apply {
                        moveTo(coords.first().x, yFor(0f))
                        coords.forEach { lineTo(it.x, it.y) }
                        lineTo(coords.last().x, yFor(0f))
                        close()
                    }
                    drawPath(
                        path = areaPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(lineColor.copy(alpha = 0.28f), lineColor.copy(alpha = 0.02f))
                        )
                    )

                    val strokePath = Path().apply {
                        moveTo(coords.first().x, coords.first().y)
                        coords.drop(1).forEach { lineTo(it.x, it.y) }
                    }
                    drawPath(
                        path = strokePath,
                        color = lineColor,
                        style = Stroke(width = 5f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                    )
                }

                coords.forEachIndexed { idx, offset ->
                    val pt = displayPoints[idx]
                    val dotColor = if (pt.scorePercent < 0) negColor else primaryColor
                    drawCircle(color = Color.White, radius = 9f, center = offset)
                    drawCircle(color = dotColor, radius = 6f, center = offset)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                displayPoints.forEachIndexed { idx, pt ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${pt.scorePercent}%",
                            fontFamily = MonoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (pt.scorePercent < 0) ext.danger else ext.tealAccent
                        )
                        Text(
                            text = "T${points.size - displayPoints.size + idx + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MistakeRetestView(
    session: ActiveMistakeRetestSession,
    onSubmitAnswer: (PracticeQuestion, Int, Int) -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    BackHandler(onBack = onClose)

    if (session.isFinished) {
        val total = session.questions.size
        val correct = session.questions.count { q -> session.answers[q.id] == q.correctIndex }
        val wrong = session.questions.count { q ->
            val ans = session.answers[q.id]
            ans != null && ans != q.correctIndex
        }
        val ratio = if (total > 0) correct.toFloat() / total.toFloat() else 0f
        val avgSec = session.responseTimes.values.takeIf { it.isNotEmpty() }?.average()?.toFloat()

        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    BhelCard {
                        Text(
                            text = "MISTAKE RETEST COMPLETE",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.tealAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = session.title,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(18.dp)
                        ) {
                            CircularProgressRing(
                                progress = ratio,
                                size = 90.dp,
                                strokeWidth = 9.dp,
                                activeColor = ext.success,
                                centerValue = "$correct/$total",
                                centerCaption = "Mastered"
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = "Mastered on Retest: $correct",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = ext.success
                                )
                                Text(
                                    text = "Still Needs Review: $wrong",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (wrong > 0) ext.danger else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (avgSec != null) {
                                    Text(
                                        text = String.format(Locale.US, "Avg Response Time: %.1fs / Q", avgSec),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = onClose,
                            colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("mistake_retest_done_button")
                        ) {
                            Text("Back to Mistake Notebook")
                        }
                    }
                }
            }
        }
        return
    }

    val question = session.questions.getOrNull(session.currentIndex) ?: return
    val pickedOption = session.answers[question.id]
    var questionShownAt by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(question.id) {
        questionShownAt = System.currentTimeMillis()
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "retest_top") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onClose,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("retest_exit_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Exit Retest")
                    }
                    MetricPillBadge(
                        label = "Q${session.currentIndex + 1} / ${session.questions.size}",
                        containerColor = ext.tealSurface,
                        contentColor = ext.onTealSurface
                    )
                }
            }

            item(key = "retest_q_${question.id}") {
                BhelCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = session.title.uppercase(Locale.US),
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.warning,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        MetricPillBadge(
                            label = shortSubjectLabel(question.subject),
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = question.question,
                        style = MaterialTheme.typography.titleMedium.copy(fontSize = 16.sp, lineHeight = 24.sp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        question.options.forEachIndexed { idx, opt ->
                            val isAnswered = pickedOption != null
                            val isChosen = pickedOption == idx
                            val isCorrectOpt = idx == question.correctIndex

                            val borderColor = when {
                                isAnswered && isCorrectOpt -> ext.success
                                isAnswered && isChosen && !isCorrectOpt -> ext.danger
                                else -> ext.cardBorder
                            }
                            val bgColor = when {
                                isAnswered && isCorrectOpt -> ext.successSurface
                                isAnswered && isChosen && !isCorrectOpt -> ext.dangerSurface
                                else -> MaterialTheme.colorScheme.surface
                            }
                            val badgeBg = when {
                                isAnswered && isCorrectOpt -> ext.success
                                isAnswered && isChosen && !isCorrectOpt -> ext.danger
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable(enabled = !isAnswered) {
                                        val elapsedSec = ((System.currentTimeMillis() - questionShownAt) / 1000L)
                                            .toInt()
                                            .coerceIn(1, 600)
                                        onSubmitAnswer(question, idx, elapsedSec)
                                    }
                                    .testTag("retest_option_$idx"),
                                shape = RoundedCornerShape(14.dp),
                                color = bgColor,
                                border = BorderStroke(1.2.dp, borderColor)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .clip(CircleShape)
                                            .background(badgeBg),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = ('A' + idx).toString(),
                                            fontFamily = MonoFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = if (isAnswered && (isCorrectOpt || isChosen)) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text(
                                        text = opt,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isAnswered && isCorrectOpt) {
                                        Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = ext.success, modifier = Modifier.size(20.dp))
                                    } else if (isAnswered && isChosen) {
                                        Icon(Icons.Filled.Cancel, contentDescription = "Incorrect", tint = ext.danger, modifier = Modifier.size(20.dp))
                                    }
                                }
                            }
                        }
                    }

                    AnimatedVisibility(visible = pickedOption != null) {
                        Column {
                            Spacer(modifier = Modifier.height(14.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = ext.formulaSurface,
                                border = BorderStroke(1.dp, ext.cardBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = ext.tealAccent, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = if (pickedOption == question.correctIndex) {
                                                "Mastered! Marked Resolved in Mistake Notebook"
                                            } else {
                                                "Repeated Mistake Logged · Review Concept Carefully"
                                            },
                                            style = MaterialTheme.typography.titleSmall,
                                            color = if (pickedOption == question.correctIndex) ext.success else ext.danger
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = question.explanation,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item(key = "retest_nav") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onPrevious,
                        enabled = session.currentIndex > 0,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Previous")
                    }
                    Button(
                        onClick = onNext,
                        enabled = pickedOption != null,
                        colors = ButtonDefaults.buttonColors(containerColor = ext.tealAccent),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("retest_next_button")
                    ) {
                        Text(if (session.currentIndex < session.questions.lastIndex) "Next Mistake" else "Finish Retest")
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}
