package com.example.data.analytics

import com.example.data.model.BhelSubjects
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.PracticeQuestion
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

data class DailyStudyBar(
    val epochDay: Long,
    val dayKey: String,
    val shortLabel: String,
    val minutesStudied: Int,
    val hoursStudied: Float
)

data class SubjectPerformanceMetric(
    val subject: String,
    val officialQuestionQuota: Int,
    val attemptedCount: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val positiveMarks: Float,
    val negativeMarksDeducted: Float,
    val netMarks: Float,
    val accuracyPercent: Int?,
    val avgResponseSeconds: Float?,
    val activeMistakeCount: Int,
    val repeatedMistakeCount: Int
) {
    val hasData: Boolean get() = attemptedCount > 0
}

data class TopicPerformanceMetric(
    val topicId: String,
    val topicTitle: String,
    val subject: String,
    val weightagePercent: Int,
    val attemptedCount: Int,
    val correctCount: Int,
    val incorrectCount: Int,
    val accuracyPercent: Int?,
    val avgResponseSeconds: Float?,
    val activeMistakeCount: Int,
    val repeatedMistakeCount: Int,
    val syllabusProgressPercent: Int,
    val needsRevision: Boolean
) {
    val hasData: Boolean get() = attemptedCount > 0
}

data class MockTrendPoint(
    val resultId: Int,
    val testTitle: String,
    val dayKey: String,
    val netScore: Float,
    val maxScore: Float,
    val scorePercent: Int,
    val accuracyPercent: Int,
    val negativeMarksDeducted: Float
)

data class EnrichedMistakeEntry(
    val note: MistakeNoteEntity,
    val question: PracticeQuestion,
    val topicTitle: String
) {
    val isRepeated: Boolean get() = note.wrongCount >= 2
}

data class WeakAreaInsight(
    val topicId: String,
    val topicTitle: String,
    val subject: String,
    val accuracyPercent: Int?,
    val attemptedCount: Int,
    val activeMistakeCount: Int,
    val repeatedMistakeCount: Int,
    val avgResponseSeconds: Float?,
    val severityScore: Int,
    val reasonSummary: String
)

data class RevisionRecommendation(
    val topicId: String,
    val topicTitle: String,
    val subject: String,
    val priorityLabel: String,
    val reason: String,
    val suggestedMinutes: Int,
    val priorityRankScore: Int
)

data class WeeklyPerformanceReport(
    val weekLabel: String,
    val dateRangeLabel: String,
    val startEpochDay: Long,
    val endEpochDay: Long,
    val studyMinutesLogged: Int,
    val studyHoursLogged: Float,
    val weeklyTargetMinutes: Int,
    val targetAchievementPercent: Int,
    val questionsAttempted: Int,
    val questionsCorrect: Int,
    val questionsIncorrect: Int,
    val accuracyPercent: Int?,
    val avgResponseSeconds: Float?,
    val mocksCompleted: Int,
    val avgMockScorePercent: Int?,
    val bestMockNetScore: Float?,
    val negativeMarksLost: Float,
    val newMistakesLogged: Int,
    val mistakesMastered: Int,
    val revisionsCompleted: Int,
    val subtopicsCompleted: Int,
    val strongestTopic: TopicPerformanceMetric?,
    val focusTopicForNextWeek: TopicPerformanceMetric?,
    val dailyBars: List<DailyStudyBar>
)

data class PerformanceAnalyticsSnapshot(
    val todayStudyMinutes: Int = 0,
    val todayStudyHours: Float = 0f,
    val weeklyStudyMinutes: Int = 0,
    val weeklyStudyHours: Float = 0f,
    val totalStudyHours: Float = 0f,
    val dailyTargetMinutes: Int = 480,
    val dailyHoursChart: List<DailyStudyBar> = emptyList(),
    val overallSyllabusPercent: Int = 0,
    val technicalSyllabusPercent: Int = 0,
    val completedSubtopics: Int = 0,
    val totalSubtopics: Int = 0,
    val totalRevisionTasks: Int = 0,
    val completedRevisionTasks: Int = 0,
    val revisionCompletionPercent: Int = 0,
    val totalQuestionsAttempted: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val totalIncorrectAnswers: Int = 0,
    val overallAccuracyPercent: Int? = null,
    val overallAvgResponseSeconds: Float? = null,
    val totalMocksTaken: Int = 0,
    val avgMockAccuracyPercent: Int? = null,
    val bestMockPercent: Int? = null,
    val totalNegativeMarksLost: Float = 0f,
    val mockScoreTrend: List<MockTrendPoint> = emptyList(),
    val subjectMetrics: List<SubjectPerformanceMetric> = emptyList(),
    val topicMetrics: List<TopicPerformanceMetric> = emptyList(),
    val attemptedTopicMetrics: List<TopicPerformanceMetric> = emptyList(),
    val mistakeEntries: List<EnrichedMistakeEntry> = emptyList(),
    val activeMistakeCount: Int = 0,
    val resolvedMistakeCount: Int = 0,
    val repeatedMistakeCount: Int = 0,
    val activeRepeatedMistakeCount: Int = 0,
    val weakAreas: List<WeakAreaInsight> = emptyList(),
    val revisionRecommendations: List<RevisionRecommendation> = emptyList(),
    val currentWeekReport: WeeklyPerformanceReport? = null,
    val previousWeekReport: WeeklyPerformanceReport? = null
)

/**
 * Pure, deterministic student performance analytics engine.
 * Strict integrity rule: computes ONLY from genuine persisted logs, attempts, mocks, mistakes,
 * and syllabus checkboxes — NEVER invents fake scores, fake study hours, or fake progress.
 */
object PerformanceAnalyticsEngine {

    private const val MILLIS_PER_DAY = 86_400_000L

    fun compute(
        todayEpochDay: Long,
        dailyTargetMinutes: Int,
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        plannerTasks: List<PlannerTaskEntity>,
        studyLogs: List<StudySessionLogEntity>,
        attempts: List<PracticeAttemptEntity>,
        mockResults: List<MockTestResultEntity>,
        mistakes: List<MistakeNoteEntity>,
        allQuestions: List<PracticeQuestion>
    ): PerformanceAnalyticsSnapshot {
        val topicsById = topics.associateBy { it.id }
        val questionsById = allQuestions.associateBy { it.id }

        // 1. Daily Study Hours (strictly from persisted StudySessionLogEntity)
        val todayMinutes = studyLogs.filter { it.epochDay == todayEpochDay }.sumOf { it.minutesStudied }
        val totalMinutes = studyLogs.sumOf { it.minutesStudied }
        val last7DaysBars = buildDailyBars(
            endEpochDay = todayEpochDay,
            days = 7,
            studyLogs = studyLogs
        )
        val weeklyMinutes = last7DaysBars.sumOf { it.minutesStudied }

        // 2. Syllabus Completion (strictly from real user subtopic checkmarks)
        val totalSubs = subtopics.size
        val completedSubs = subtopics.count { it.isCompleted }
        val overallSylPct = if (totalSubs > 0) ((completedSubs.toFloat() / totalSubs) * 100f).roundToInt() else 0
        val techSubs = subtopics.filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
        val techSylPct = if (techSubs.isNotEmpty()) {
            ((techSubs.count { it.isCompleted }.toFloat() / techSubs.size) * 100f).roundToInt()
        } else 0

        // 3. Revision Completion (from real planner revision tasks)
        val revisionTasks = plannerTasks.filter {
            it.typeEnum == PlannerTaskType.SPACED_REVISION || it.typeEnum == PlannerTaskType.WEAK_REVISION
        }
        val completedRevTasks = revisionTasks.count {
            it.isCompleted || it.revisionStatusEnum == PlannerRevisionStatus.REVISED
        }
        val revisionPct = if (revisionTasks.isNotEmpty()) {
            ((completedRevTasks.toFloat() / revisionTasks.size) * 100f).roundToInt().coerceIn(0, 100)
        } else 0

        // 4. Overall MCQ & Response Time metrics
        val totalAttempted = attempts.size
        val totalCorrect = attempts.count { it.isCorrect }
        val totalIncorrect = attempts.count { !it.isCorrect }
        val overallAccuracy = if (totalAttempted > 0) {
            ((totalCorrect.toFloat() / totalAttempted) * 100f).roundToInt().coerceIn(0, 100)
        } else null

        val timedAttempts = attempts.filter { it.responseTimeSeconds > 0 }
        val overallAvgRespSec = if (timedAttempts.isNotEmpty()) {
            roundOneDecimal(timedAttempts.map { it.responseTimeSeconds }.average().toFloat())
        } else null

        // 5. Mock Test Scores & Trend (oldest -> newest for chart)
        val chronologicalMocks = mockResults.sortedBy { it.timestampMillis }
        val mockTrend = chronologicalMocks.map { res ->
            val pct = if (res.maxScore > 0f) {
                ((res.netScore / res.maxScore) * 100f).roundToInt().coerceIn(-25, 100)
            } else 0
            val neg = if (res.negativeMarksDeducted > 0f || res.wrongCount == 0) {
                res.negativeMarksDeducted
            } else {
                res.wrongCount * 0.25f
            }
            MockTrendPoint(
                resultId = res.id,
                testTitle = res.testTitle,
                dayKey = res.dayKey,
                netScore = res.netScore,
                maxScore = res.maxScore,
                scorePercent = pct,
                accuracyPercent = res.accuracyPercent,
                negativeMarksDeducted = roundTwoDecimals(neg)
            )
        }
        val avgMockAcc = if (mockResults.isNotEmpty()) {
            mockResults.map { it.accuracyPercent }.average().roundToInt()
        } else null
        val bestMockPct = mockTrend.maxOfOrNull { it.scorePercent }
        val totalNegLost = roundTwoDecimals(mockTrend.sumOf { it.negativeMarksDeducted.toDouble() }.toFloat())

        // 6. Enriched Mistake Notebook & Repeated Mistakes
        val enrichedMistakes = mistakes.mapNotNull { note ->
            val q = questionsById[note.questionId] ?: return@mapNotNull null
            val topicTitle = topicsById[note.topicId]?.title ?: note.subject
            EnrichedMistakeEntry(
                note = note,
                question = q,
                topicTitle = topicTitle
            )
        }.sortedWith(
            compareBy<EnrichedMistakeEntry> { it.note.isResolved }
                .thenByDescending { it.note.wrongCount }
                .thenByDescending { it.note.lastMistakeMillis }
        )
        val activeMistakes = enrichedMistakes.count { !it.note.isResolved }
        val resolvedMistakes = enrichedMistakes.count { it.note.isResolved }
        val repeatedMistakes = enrichedMistakes.count { it.isRepeated }
        val activeRepeatedMistakes = enrichedMistakes.count { !it.note.isResolved && it.isRepeated }

        // 7. Subject-Wise Marks & Accuracy (+1.0 / -0.25)
        val quotaBySubject = mapOf(
            BhelSubjects.ELECTRICAL_ENGINEERING to 100,
            BhelSubjects.REASONING to 20,
            BhelSubjects.GENERAL_KNOWLEDGE to 10,
            BhelSubjects.ENGLISH to 20
        )
        val subjectOrder = listOf(
            BhelSubjects.ELECTRICAL_ENGINEERING,
            BhelSubjects.REASONING,
            BhelSubjects.GENERAL_KNOWLEDGE,
            BhelSubjects.ENGLISH
        )
        val subjectMetrics = subjectOrder.map { subject ->
            val subAttempts = attempts.filter { it.subject == subject }
            val corr = subAttempts.count { it.isCorrect }
            val inc = subAttempts.count { !it.isCorrect }
            val pos = roundTwoDecimals(corr * 1.0f)
            val neg = roundTwoDecimals(inc * 0.25f)
            val net = roundTwoDecimals(pos - neg)
            val acc = if (subAttempts.isNotEmpty()) {
                ((corr.toFloat() / subAttempts.size) * 100f).roundToInt()
            } else null
            val subTimed = subAttempts.filter { it.responseTimeSeconds > 0 }
            val avgResp = if (subTimed.isNotEmpty()) {
                roundOneDecimal(subTimed.map { it.responseTimeSeconds }.average().toFloat())
            } else null
            val subMistakes = mistakes.filter { it.subject == subject }
            SubjectPerformanceMetric(
                subject = subject,
                officialQuestionQuota = quotaBySubject[subject] ?: 10,
                attemptedCount = subAttempts.size,
                correctCount = corr,
                incorrectCount = inc,
                positiveMarks = pos,
                negativeMarksDeducted = neg,
                netMarks = net,
                accuracyPercent = acc,
                avgResponseSeconds = avgResp,
                activeMistakeCount = subMistakes.count { !it.isResolved },
                repeatedMistakeCount = subMistakes.count { it.wrongCount >= 2 }
            )
        }

        // 8. Topic-Wise Accuracy & Response Time
        val topicMetrics = topics.map { topic ->
            val topAttempts = attempts.filter { it.topicId == topic.id }
            val corr = topAttempts.count { it.isCorrect }
            val inc = topAttempts.count { !it.isCorrect }
            val acc = if (topAttempts.isNotEmpty()) {
                ((corr.toFloat() / topAttempts.size) * 100f).roundToInt()
            } else null
            val topTimed = topAttempts.filter { it.responseTimeSeconds > 0 }
            val avgResp = if (topTimed.isNotEmpty()) {
                roundOneDecimal(topTimed.map { it.responseTimeSeconds }.average().toFloat())
            } else null
            val topMistakes = mistakes.filter { it.topicId == topic.id }
            TopicPerformanceMetric(
                topicId = topic.id,
                topicTitle = topic.title,
                subject = topic.subject,
                weightagePercent = topic.weightagePercent,
                attemptedCount = topAttempts.size,
                correctCount = corr,
                incorrectCount = inc,
                accuracyPercent = acc,
                avgResponseSeconds = avgResp,
                activeMistakeCount = topMistakes.count { !it.isResolved },
                repeatedMistakeCount = topMistakes.count { it.wrongCount >= 2 },
                syllabusProgressPercent = topic.progressPercent,
                needsRevision = topic.needsRevision
            )
        }
        val attemptedTopicMetrics = topicMetrics
            .filter { it.hasData }
            .sortedWith(compareBy<TopicPerformanceMetric> { it.accuracyPercent ?: 100 }.thenByDescending { it.activeMistakeCount })

        // 9. Weak Areas Dashboard (strictly data-driven from real test/practice mistakes & low accuracy!)
        val weakAreas = topicMetrics.mapNotNull { tm ->
            val lowAccuracy = tm.accuracyPercent != null && tm.accuracyPercent < 65
            val hasMistakes = tm.activeMistakeCount > 0 || tm.repeatedMistakeCount > 0
            if (!lowAccuracy && !hasMistakes) return@mapNotNull null

            val accPenalty = if (tm.accuracyPercent != null) (100 - tm.accuracyPercent) else 0
            val severity = (tm.repeatedMistakeCount * 35) +
                (tm.activeMistakeCount * 18) +
                accPenalty +
                (tm.weightagePercent / 2)

            val reasonParts = mutableListOf<String>()
            if (tm.repeatedMistakeCount > 0) {
                reasonParts.add("${tm.repeatedMistakeCount} repeated mistake${if (tm.repeatedMistakeCount == 1) "" else "s"}")
            }
            if (tm.accuracyPercent != null) {
                reasonParts.add("${tm.accuracyPercent}% accuracy (${tm.correctCount}/${tm.attemptedCount})")
            }
            if (tm.activeMistakeCount > 0) {
                reasonParts.add("${tm.activeMistakeCount} active mistake${if (tm.activeMistakeCount == 1) "" else "s"}")
            }
            if (tm.avgResponseSeconds != null && tm.avgResponseSeconds > 45f) {
                reasonParts.add("Slow avg ${tm.avgResponseSeconds.roundToInt()}s/Q")
            }

            WeakAreaInsight(
                topicId = tm.topicId,
                topicTitle = tm.topicTitle,
                subject = tm.subject,
                accuracyPercent = tm.accuracyPercent,
                attemptedCount = tm.attemptedCount,
                activeMistakeCount = tm.activeMistakeCount,
                repeatedMistakeCount = tm.repeatedMistakeCount,
                avgResponseSeconds = tm.avgResponseSeconds,
                severityScore = severity,
                reasonSummary = reasonParts.joinToString(" · ")
            )
        }.sortedByDescending { it.severityScore }

        // 10. Automatic Next-Topic Revision Recommendations based on real test performance
        val recommendations = buildRevisionRecommendations(topicMetrics)

        // 11. Weekly Performance Reports (This Week & Previous Week)
        val currentWeek = buildWeeklyReport(
            weekLabel = "This Week (Last 7 Days)",
            endEpochDay = todayEpochDay,
            dailyTargetMinutes = dailyTargetMinutes,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = plannerTasks,
            studyLogs = studyLogs,
            attempts = attempts,
            mockResults = mockResults,
            mistakes = mistakes
        )
        val previousWeek = buildWeeklyReport(
            weekLabel = "Previous Week",
            endEpochDay = todayEpochDay - 7L,
            dailyTargetMinutes = dailyTargetMinutes,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = plannerTasks,
            studyLogs = studyLogs,
            attempts = attempts,
            mockResults = mockResults,
            mistakes = mistakes
        )

        return PerformanceAnalyticsSnapshot(
            todayStudyMinutes = todayMinutes,
            todayStudyHours = roundOneDecimal(todayMinutes / 60f),
            weeklyStudyMinutes = weeklyMinutes,
            weeklyStudyHours = roundOneDecimal(weeklyMinutes / 60f),
            totalStudyHours = roundOneDecimal(totalMinutes / 60f),
            dailyTargetMinutes = dailyTargetMinutes,
            dailyHoursChart = last7DaysBars,
            overallSyllabusPercent = overallSylPct,
            technicalSyllabusPercent = techSylPct,
            completedSubtopics = completedSubs,
            totalSubtopics = totalSubs,
            totalRevisionTasks = revisionTasks.size,
            completedRevisionTasks = completedRevTasks,
            revisionCompletionPercent = revisionPct,
            totalQuestionsAttempted = totalAttempted,
            totalCorrectAnswers = totalCorrect,
            totalIncorrectAnswers = totalIncorrect,
            overallAccuracyPercent = overallAccuracy,
            overallAvgResponseSeconds = overallAvgRespSec,
            totalMocksTaken = mockResults.size,
            avgMockAccuracyPercent = avgMockAcc,
            bestMockPercent = bestMockPct,
            totalNegativeMarksLost = totalNegLost,
            mockScoreTrend = mockTrend,
            subjectMetrics = subjectMetrics,
            topicMetrics = topicMetrics,
            attemptedTopicMetrics = attemptedTopicMetrics,
            mistakeEntries = enrichedMistakes,
            activeMistakeCount = activeMistakes,
            resolvedMistakeCount = resolvedMistakes,
            repeatedMistakeCount = repeatedMistakes,
            activeRepeatedMistakeCount = activeRepeatedMistakes,
            weakAreas = weakAreas,
            revisionRecommendations = recommendations,
            currentWeekReport = currentWeek,
            previousWeekReport = previousWeek
        )
    }

    private fun buildRevisionRecommendations(
        topicMetrics: List<TopicPerformanceMetric>
    ): List<RevisionRecommendation> {
        return topicMetrics.mapNotNull { tm ->
            val hasRepeated = tm.repeatedMistakeCount > 0
            val lowAcc = tm.accuracyPercent != null && tm.accuracyPercent < 65
            val medAccWithMistakes = tm.accuracyPercent != null && tm.accuracyPercent < 85 && tm.activeMistakeCount > 0
            val slowResponse = tm.avgResponseSeconds != null && tm.avgResponseSeconds >= 45f && tm.attemptedCount >= 2

            if (!hasRepeated && !lowAcc && !medAccWithMistakes && !slowResponse) {
                return@mapNotNull null
            }

            val accPenalty = if (tm.accuracyPercent != null) (100 - tm.accuracyPercent) else 0
            val speedPenalty = if (slowResponse) 15 else 0
            val rankScore = (tm.repeatedMistakeCount * 40) +
                (tm.activeMistakeCount * 20) +
                accPenalty +
                speedPenalty +
                tm.weightagePercent

            val priorityLabel = when {
                hasRepeated || (tm.accuracyPercent != null && tm.accuracyPercent < 45) -> "Urgent Revision"
                lowAcc || tm.activeMistakeCount >= 2 -> "High Priority"
                else -> "Speed & Accuracy Polish"
            }

            val reason = when {
                hasRepeated -> "You missed ${tm.repeatedMistakeCount} question(s) in this topic more than once. Re-read formulas and retest mistakes."
                lowAcc -> "Accuracy is ${tm.accuracyPercent}% (${tm.correctCount}/${tm.attemptedCount}). Revising core concepts will lift your score."
                slowResponse -> "Average time is ${tm.avgResponseSeconds!!.roundToInt()}s/question. Revise short notes to boost CBT speed."
                else -> "${tm.activeMistakeCount} active mistake(s) logged from recent tests. Quick review recommended."
            }

            val suggestedMins = when {
                hasRepeated -> 60
                lowAcc -> 45
                else -> 30
            }

            RevisionRecommendation(
                topicId = tm.topicId,
                topicTitle = tm.topicTitle,
                subject = tm.subject,
                priorityLabel = priorityLabel,
                reason = reason,
                suggestedMinutes = suggestedMins,
                priorityRankScore = rankScore
            )
        }.sortedByDescending { it.priorityRankScore }.take(6)
    }

    fun buildWeeklyReport(
        weekLabel: String,
        endEpochDay: Long,
        dailyTargetMinutes: Int,
        topics: List<SyllabusTopicEntity>,
        subtopics: List<SyllabusSubtopicEntity>,
        plannerTasks: List<PlannerTaskEntity>,
        studyLogs: List<StudySessionLogEntity>,
        attempts: List<PracticeAttemptEntity>,
        mockResults: List<MockTestResultEntity>,
        mistakes: List<MistakeNoteEntity>
    ): WeeklyPerformanceReport {
        val startEpochDay = endEpochDay - 6L
        val validDayKeys = (startEpochDay..endEpochDay).map { epochDayToKey(it) }.toSet()
        val dailyBars = buildDailyBars(endEpochDay, 7, studyLogs)

        val studyMins = studyLogs
            .filter { it.epochDay in startEpochDay..endEpochDay }
            .sumOf { it.minutesStudied }
        val weeklyTarget = dailyTargetMinutes * 7
        val targetPct = if (weeklyTarget > 0) {
            ((studyMins.toFloat() / weeklyTarget) * 100f).roundToInt().coerceIn(0, 100)
        } else 0

        val weekAttempts = attempts.filter { attempt ->
            val key = attempt.dayKey.ifBlank { millisToDayKey(attempt.timestampMillis) }
            key in validDayKeys
        }
        val qAtt = weekAttempts.size
        val qCorr = weekAttempts.count { it.isCorrect }
        val qInc = weekAttempts.count { !it.isCorrect }
        val acc = if (qAtt > 0) ((qCorr.toFloat() / qAtt) * 100f).roundToInt() else null
        val timedWeek = weekAttempts.filter { it.responseTimeSeconds > 0 }
        val avgResp = if (timedWeek.isNotEmpty()) {
            roundOneDecimal(timedWeek.map { it.responseTimeSeconds }.average().toFloat())
        } else null

        val weekMocks = mockResults.filter { it.dayKey in validDayKeys }
        val avgMockPct = if (weekMocks.isNotEmpty()) {
            weekMocks.map { m ->
                if (m.maxScore > 0f) ((m.netScore / m.maxScore) * 100f).roundToInt() else 0
            }.average().roundToInt()
        } else null
        val bestMockNet = weekMocks.maxOfOrNull { it.netScore }
        val negLost = roundTwoDecimals(
            weekMocks.sumOf { m ->
                val neg = if (m.negativeMarksDeducted > 0f || m.wrongCount == 0) m.negativeMarksDeducted else m.wrongCount * 0.25f
                neg.toDouble()
            }.toFloat()
        )

        val newMistakes = mistakes.count { m ->
            val key = m.lastMistakeDayKey.ifBlank { millisToDayKey(m.lastMistakeMillis) }
            key in validDayKeys
        }
        val masteredMistakes = mistakes.count { m ->
            m.isResolved && m.lastRetestedMillis > 0L && millisToDayKey(m.lastRetestedMillis) in validDayKeys
        }
        val revisionsDone = plannerTasks.count { t ->
            (t.typeEnum == PlannerTaskType.SPACED_REVISION || t.typeEnum == PlannerTaskType.WEAK_REVISION) &&
                (t.isCompleted || t.revisionStatusEnum == PlannerRevisionStatus.REVISED) &&
                t.lastUpdatedMillis > 0L &&
                millisToDayKey(t.lastUpdatedMillis) in validDayKeys
        }
        val subtopicsDone = subtopics.count { s ->
            s.isCompleted && s.lastUpdatedMillis > 0L && millisToDayKey(s.lastUpdatedMillis) in validDayKeys
        }

        val topicsById = topics.associateBy { it.id }
        val weekTopicStats = weekAttempts.groupBy { it.topicId }.mapNotNull { (tid, list) ->
            val topic = topicsById[tid] ?: return@mapNotNull null
            val corr = list.count { it.isCorrect }
            val inc = list.count { !it.isCorrect }
            val tAcc = ((corr.toFloat() / list.size) * 100f).roundToInt()
            val timed = list.filter { it.responseTimeSeconds > 0 }
            TopicPerformanceMetric(
                topicId = tid,
                topicTitle = topic.title,
                subject = topic.subject,
                weightagePercent = topic.weightagePercent,
                attemptedCount = list.size,
                correctCount = corr,
                incorrectCount = inc,
                accuracyPercent = tAcc,
                avgResponseSeconds = if (timed.isNotEmpty()) roundOneDecimal(timed.map { it.responseTimeSeconds }.average().toFloat()) else null,
                activeMistakeCount = mistakes.count { it.topicId == tid && !it.isResolved },
                repeatedMistakeCount = mistakes.count { it.topicId == tid && it.wrongCount >= 2 },
                syllabusProgressPercent = topic.progressPercent,
                needsRevision = topic.needsRevision
            )
        }

        val strongest = weekTopicStats
            .filter { (it.accuracyPercent ?: 0) >= 60 }
            .maxWithOrNull(compareBy<TopicPerformanceMetric> { it.accuracyPercent ?: 0 }.thenBy { it.attemptedCount })
        val focusNext = weekTopicStats
            .minWithOrNull(compareBy<TopicPerformanceMetric> { it.accuracyPercent ?: 100 }.thenByDescending { it.incorrectCount })

        val rangeLabel = "${formatShortDate(startEpochDay)} – ${formatShortDate(endEpochDay)}"

        return WeeklyPerformanceReport(
            weekLabel = weekLabel,
            dateRangeLabel = rangeLabel,
            startEpochDay = startEpochDay,
            endEpochDay = endEpochDay,
            studyMinutesLogged = studyMins,
            studyHoursLogged = roundOneDecimal(studyMins / 60f),
            weeklyTargetMinutes = weeklyTarget,
            targetAchievementPercent = targetPct,
            questionsAttempted = qAtt,
            questionsCorrect = qCorr,
            questionsIncorrect = qInc,
            accuracyPercent = acc,
            avgResponseSeconds = avgResp,
            mocksCompleted = weekMocks.size,
            avgMockScorePercent = avgMockPct,
            bestMockNetScore = bestMockNet,
            negativeMarksLost = negLost,
            newMistakesLogged = newMistakes,
            mistakesMastered = masteredMistakes,
            revisionsCompleted = revisionsDone,
            subtopicsCompleted = subtopicsDone,
            strongestTopic = strongest,
            focusTopicForNextWeek = focusNext,
            dailyBars = dailyBars
        )
    }

    private fun buildDailyBars(
        endEpochDay: Long,
        days: Int,
        studyLogs: List<StudySessionLogEntity>
    ): List<DailyStudyBar> {
        val byEpochDay = studyLogs.groupBy { it.epochDay }
        return ((endEpochDay - (days - 1))..endEpochDay).map { day ->
            val mins = byEpochDay[day].orEmpty().sumOf { it.minutesStudied }
            DailyStudyBar(
                epochDay = day,
                dayKey = epochDayToKey(day),
                shortLabel = formatDayOfWeekShort(day),
                minutesStudied = mins,
                hoursStudied = roundOneDecimal(mins / 60f)
            )
        }
    }

    fun epochDayToKey(epochDay: Long): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(Date(epochDay * MILLIS_PER_DAY))
    }

    private fun millisToDayKey(millis: Long): String {
        if (millis <= 0L) return ""
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date(millis))
    }

    private fun formatShortDate(epochDay: Long): String {
        val sdf = SimpleDateFormat("dd MMM", Locale.US)
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(Date(epochDay * MILLIS_PER_DAY))
    }

    private fun formatDayOfWeekShort(epochDay: Long): String {
        val sdf = SimpleDateFormat("EEE", Locale.US)
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(Date(epochDay * MILLIS_PER_DAY))
    }

    private fun roundOneDecimal(value: Float): Float =
        (value * 10f).roundToInt() / 10f

    private fun roundTwoDecimals(value: Float): Float =
        (value * 100f).roundToInt() / 100f
}
