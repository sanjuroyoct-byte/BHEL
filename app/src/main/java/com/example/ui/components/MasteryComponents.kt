package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.mastery.MasteryActionType
import com.example.data.mastery.MasteryState
import com.example.data.mastery.NextRecommendedAction
import com.example.data.mastery.SubtopicMasterySnapshot
import com.example.ui.theme.BhelTheme
import com.example.ui.theme.MonoFontFamily

@Composable
fun masteryStateColors(state: MasteryState): Triple<Color, Color, ImageVector> {
    val ext = BhelTheme.extendedColors
    return when (state) {
        MasteryState.NOT_STARTED -> Triple(
            MaterialTheme.colorScheme.surfaceVariant,
            MaterialTheme.colorScheme.onSurfaceVariant,
            Icons.Filled.Schedule
        )
        MasteryState.LEARNING -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            Icons.Filled.MenuBook
        )
        MasteryState.PRACTISING -> Triple(
            ext.tealSurface,
            ext.onTealSurface,
            Icons.Filled.Quiz
        )
        MasteryState.REVISION_DUE -> Triple(
            ext.warningSurface,
            ext.warning,
            Icons.Filled.Flag
        )
        MasteryState.MASTERED -> Triple(
            ext.successSurface,
            ext.success,
            Icons.Filled.Verified
        )
    }
}

@Composable
fun MasteryStateBadge(
    state: MasteryState,
    modifier: Modifier = Modifier
) {
    val (bg, fg, icon) = masteryStateColors(state)
    MetricPillBadge(
        label = state.label,
        containerColor = bg,
        contentColor = fg,
        icon = icon,
        modifier = modifier.testTag("mastery_badge_${state.name.lowercase()}")
    )
}

@Composable
fun MasteryFiveStatePillRow(
    notStartedCount: Int,
    learningCount: Int,
    practisingCount: Int,
    revisionDueCount: Int,
    masteredCount: Int,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        item {
            MetricPillBadge(
                label = "$masteredCount Mastered",
                containerColor = ext.successSurface,
                contentColor = ext.success,
                icon = Icons.Filled.Verified
            )
        }
        item {
            MetricPillBadge(
                label = "$revisionDueCount Revision Due",
                containerColor = ext.warningSurface,
                contentColor = ext.warning,
                icon = Icons.Filled.Flag
            )
        }
        item {
            MetricPillBadge(
                label = "$practisingCount Practising",
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface,
                icon = Icons.Filled.Quiz
            )
        }
        item {
            MetricPillBadge(
                label = "$learningCount Learning",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                icon = Icons.Filled.MenuBook
            )
        }
        item {
            MetricPillBadge(
                label = "$notStartedCount Not Started",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                icon = Icons.Filled.Schedule
            )
        }
    }
}

@Composable
fun NextRecommendedActionStrip(
    action: NextRecommendedAction,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val ext = BhelTheme.extendedColors
    val isUrgent = action.type == MasteryActionType.RETEACH_WEAK_AND_RETEST ||
        action.type == MasteryActionType.RETENTION_REVISION_CHECK
    val borderColor = if (isUrgent) ext.warning.copy(alpha = 0.55f) else ext.tealAccent.copy(alpha = 0.45f)
    val bgColor = if (isUrgent) ext.warningSurface.copy(alpha = 0.55f) else ext.tealSurface.copy(alpha = 0.5f)
    val accent = if (isUrgent) ext.warning else ext.tealAccent

    Surface(
        onClick = onActionClick,
        shape = RoundedCornerShape(12.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier
            .fillMaxWidth()
            .testTag("next_action_${action.targetSubtopicId}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = if (compact) 8.dp else 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.AutoAwesome,
                contentDescription = null,
                tint = accent,
                modifier = Modifier.size(18.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "NEXT ACTION · ${action.buttonLabel.uppercase()}",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = action.headline,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = if (compact) 1 else 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (!compact) {
                    Text(
                        text = action.rationale,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = action.buttonLabel,
                tint = accent,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun MasteryThreeGateChecklistCard(
    snapshot: SubtopicMasterySnapshot,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = BhelTheme.extendedColors
    BhelCard(
        borderColor = when (snapshot.state) {
            MasteryState.MASTERED -> ext.success.copy(alpha = 0.55f)
            MasteryState.REVISION_DUE -> ext.warning.copy(alpha = 0.55f)
            else -> ext.tealAccent.copy(alpha = 0.45f)
        },
        modifier = modifier.testTag("mastery_three_gate_card")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "TOPIC MASTERY TRACKER",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.7.sp
                    ),
                    color = ext.tealAccent
                )
                Text(
                    text = "3 Mandatory Gates (Non-Repeated Questions)",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            MasteryStateBadge(state = snapshot.state)
        }

        Spacer(modifier = Modifier.height(10.dp))

        MasteryGateRow(
            gateNumber = 1,
            title = "Complete the Lesson",
            statusText = if (snapshot.lessonCompleted) "Done" else "Pending",
            passed = snapshot.lessonCompleted
        )
        Spacer(modifier = Modifier.height(6.dp))
        MasteryGateRow(
            gateNumber = 2,
            title = "Pass Concept Test (≥80%)",
            statusText = when {
                snapshot.conceptTestPassed -> "Passed (${snapshot.conceptTestBestScorePercent}%)"
                snapshot.conceptTestBestScorePercent > 0 -> "Best ${snapshot.conceptTestBestScorePercent}%"
                else -> "Pending"
            },
            passed = snapshot.conceptTestPassed
        )
        Spacer(modifier = Modifier.height(6.dp))
        MasteryGateRow(
            gateNumber = 3,
            title = "Score ≥80% in Mastery Test",
            statusText = when {
                snapshot.masteryTestPassed -> "Passed (${snapshot.masteryTestBestScorePercent}%)"
                snapshot.masteryTestBestScorePercent > 0 -> "Best ${snapshot.masteryTestBestScorePercent}%"
                else -> "Pending"
            },
            passed = snapshot.masteryTestPassed
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MetricPillBadge(
                label = "Retention ${snapshot.retentionPercent}%",
                containerColor = if (snapshot.retentionPercent >= 80) ext.successSurface else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (snapshot.retentionPercent >= 80) ext.success else MaterialTheme.colorScheme.onSurfaceVariant
            )
            MetricPillBadge(
                label = "${snapshot.uniqueQuestionsMasteredCount} Unique Qs Seen",
                containerColor = ext.tealSurface,
                contentColor = ext.onTealSurface
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = onActionClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (snapshot.state == MasteryState.REVISION_DUE) ext.warning else ext.tealAccent,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("mastery_recommended_action_button")
        ) {
            Text(
                text = "Next: ${snapshot.nextAction.buttonLabel} — ${snapshot.nextAction.headline}",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
        }
    }
}

@Composable
private fun MasteryGateRow(
    gateNumber: Int,
    title: String,
    statusText: String,
    passed: Boolean
) {
    val ext = BhelTheme.extendedColors
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector = if (passed) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
            contentDescription = if (passed) "Gate passed" else "Gate pending",
            tint = if (passed) ext.success else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = "$gateNumber. $title",
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = if (passed) FontWeight.SemiBold else FontWeight.Normal
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = statusText,
            fontFamily = MonoFontFamily,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = if (passed) ext.success else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
