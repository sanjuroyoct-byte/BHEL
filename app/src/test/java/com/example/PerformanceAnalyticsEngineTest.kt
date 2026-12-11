package com.example

import com.example.data.analytics.PerformanceAnalyticsEngine
import com.example.data.model.BhelSubjects
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PlannerTaskType
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PerformanceAnalyticsEngineTest {

    private val topics = OfficialSyllabusSeed.officialTopics
    private val subtopics = OfficialSyllabusSeed.officialSubtopics
    private val questions = BhelSeedContent.questionBank

    @Test
    fun freshStudentState_neverShowsFakeScoresOrFakeProgress() {
        val today = 20500L
        val snapshot = PerformanceAnalyticsEngine.compute(
            todayEpochDay = today,
            dailyTargetMinutes = 480,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = emptyList(),
            studyLogs = emptyList(),
            attempts = emptyList(),
            mockResults = emptyList(),
            mistakes = emptyList(),
            allQuestions = questions
        )

        assertEquals(0, snapshot.todayStudyMinutes)
        assertEquals(0f, snapshot.todayStudyHours, 0.001f)
        assertEquals(0, snapshot.weeklyStudyMinutes)
        assertEquals(0, snapshot.overallSyllabusPercent)
        assertEquals(0, snapshot.technicalSyllabusPercent)
        assertEquals(0, snapshot.revisionCompletionPercent)
        assertEquals(0, snapshot.totalQuestionsAttempted)
        assertNull(snapshot.overallAccuracyPercent)
        assertNull(snapshot.overallAvgResponseSeconds)
        assertNull(snapshot.avgMockAccuracyPercent)
        assertNull(snapshot.bestMockPercent)
        assertTrue(snapshot.mockScoreTrend.isEmpty())
        assertTrue(snapshot.weakAreas.isEmpty())
        assertTrue(snapshot.revisionRecommendations.isEmpty())
        assertTrue(snapshot.mistakeEntries.isEmpty())
        assertEquals(4, snapshot.subjectMetrics.size)
        assertTrue(snapshot.subjectMetrics.none { it.hasData })
        assertEquals(7, snapshot.dailyHoursChart.size)
        assertTrue(snapshot.dailyHoursChart.all { it.minutesStudied == 0 })
    }

    @Test
    fun studyHours_andWeeklyReports_separateCurrentAndPreviousWeekAccurately() {
        val today = 20500L
        val todayKey = PerformanceAnalyticsEngine.epochDayToKey(today)
        val prevWeekDay = today - 8L
        val prevWeekKey = PerformanceAnalyticsEngine.epochDayToKey(prevWeekDay)

        val logs = listOf(
            StudySessionLogEntity(
                dayKey = todayKey,
                epochDay = today,
                minutesStudied = 180, // 3.0 hrs today
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                source = "PLANNER_TASK"
            ),
            StudySessionLogEntity(
                dayKey = PerformanceAnalyticsEngine.epochDayToKey(today - 2),
                epochDay = today - 2,
                minutesStudied = 120, // 2.0 hrs 2 days ago
                subject = BhelSubjects.REASONING,
                source = "MANUAL_LOG"
            ),
            StudySessionLogEntity(
                dayKey = prevWeekKey,
                epochDay = prevWeekDay,
                minutesStudied = 240, // 4.0 hrs in previous week
                subject = BhelSubjects.ENGLISH,
                source = "PLANNER_TASK"
            )
        )

        val snapshot = PerformanceAnalyticsEngine.compute(
            todayEpochDay = today,
            dailyTargetMinutes = 480,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = emptyList(),
            studyLogs = logs,
            attempts = emptyList(),
            mockResults = emptyList(),
            mistakes = emptyList(),
            allQuestions = questions
        )

        assertEquals(180, snapshot.todayStudyMinutes)
        assertEquals(3.0f, snapshot.todayStudyHours, 0.01f)
        assertEquals(300, snapshot.weeklyStudyMinutes)
        assertEquals(5.0f, snapshot.weeklyStudyHours, 0.01f)
        assertEquals(9.0f, snapshot.totalStudyHours, 0.01f)

        val currentWeek = snapshot.currentWeekReport
        val previousWeek = snapshot.previousWeekReport
        assertNotNull(currentWeek)
        assertNotNull(previousWeek)
        assertEquals(300, currentWeek!!.studyMinutesLogged)
        assertEquals(240, previousWeek!!.studyMinutesLogged)
    }

    @Test
    fun subjectMarks_topicAccuracy_responseTime_weakAreas_andRecommendations_areAccurate() {
        val today = 20500L
        val todayKey = PerformanceAnalyticsEngine.epochDayToKey(today)

        val eeQ1 = questions.first { it.topicId == "ee_05_machines" }
        val eeQ2 = questions.filter { it.topicId == "ee_05_machines" }[1]
        val eeBasicQ = questions.first { it.topicId == "ee_01_basic_ee" }
        val reasQ = questions.first { it.subject == BhelSubjects.REASONING }

        val attempts = listOf(
            // Machines: 0/2 correct (0%), avg response 50s -> should be top Weak Area & Urgent Recommendation!
            PracticeAttemptEntity(
                questionId = eeQ1.id,
                topicId = eeQ1.topicId,
                subject = eeQ1.subject,
                selectedOptionIndex = (eeQ1.correctIndex + 1) % 4,
                isCorrect = false,
                responseTimeSeconds = 40,
                dayKey = todayKey,
                source = "MOCK"
            ),
            PracticeAttemptEntity(
                questionId = eeQ2.id,
                topicId = eeQ2.topicId,
                subject = eeQ2.subject,
                selectedOptionIndex = (eeQ2.correctIndex + 1) % 4,
                isCorrect = false,
                responseTimeSeconds = 60,
                dayKey = todayKey,
                source = "PRACTICE"
            ),
            // Basic EE: 1/1 correct (100%), 20s -> strong, NOT a weak area!
            PracticeAttemptEntity(
                questionId = eeBasicQ.id,
                topicId = eeBasicQ.topicId,
                subject = eeBasicQ.subject,
                selectedOptionIndex = eeBasicQ.correctIndex,
                isCorrect = true,
                responseTimeSeconds = 20,
                dayKey = todayKey,
                source = "PRACTICE"
            ),
            // Reasoning: 1/1 correct (100%), 40s
            PracticeAttemptEntity(
                questionId = reasQ.id,
                topicId = reasQ.topicId,
                subject = reasQ.subject,
                selectedOptionIndex = reasQ.correctIndex,
                isCorrect = true,
                responseTimeSeconds = 40,
                dayKey = todayKey,
                source = "MOCK"
            )
        )

        val mistakes = listOf(
            MistakeNoteEntity(
                questionId = eeQ1.id,
                topicId = eeQ1.topicId,
                subject = eeQ1.subject,
                wrongCount = 3, // Repeated mistake!
                lastWrongOptionIndex = (eeQ1.correctIndex + 1) % 4,
                isResolved = false,
                lastMistakeDayKey = todayKey
            ),
            MistakeNoteEntity(
                questionId = eeQ2.id,
                topicId = eeQ2.topicId,
                subject = eeQ2.subject,
                wrongCount = 1,
                lastWrongOptionIndex = (eeQ2.correctIndex + 1) % 4,
                isResolved = true, // Mastered on retest
                retestCorrectCount = 1,
                lastMistakeDayKey = todayKey
            )
        )

        val mocks = listOf(
            MockTestResultEntity(
                id = 1,
                testId = "mixed_4_subject_mini",
                testTitle = "Mini Mock 1",
                totalQuestions = 30,
                correctCount = 20,
                wrongCount = 4,
                unattemptedCount = 6,
                netScore = 19.0f,
                maxScore = 30.0f,
                negativeMarksDeducted = 1.0f,
                accuracyPercent = 83,
                durationSeconds = 900,
                dayKey = todayKey
            )
        )

        val revTasks = listOf(
            PlannerTaskEntity(
                id = "rev_1",
                dayNumber = 2,
                sortOrder = 1,
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = "ee_05_machines",
                topicTitle = "Electrical Machines",
                subtopicId = "ee_05_machines_sub_1",
                subtopicTitle = "Transformers",
                durationMinutes = 30,
                taskType = PlannerTaskType.SPACED_REVISION.name,
                isCompleted = true,
                revisionStatus = PlannerRevisionStatus.REVISED.name
            ),
            PlannerTaskEntity(
                id = "rev_2",
                dayNumber = 3,
                sortOrder = 1,
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = "ee_01_basic_ee",
                topicTitle = "Basic Electrical Engineering",
                subtopicId = "ee_01_basic_ee_sub_1",
                subtopicTitle = "D.C. circuits",
                durationMinutes = 30,
                taskType = PlannerTaskType.WEAK_REVISION.name,
                isCompleted = false,
                revisionStatus = PlannerRevisionStatus.WEAK_REVISION.name
            )
        )

        val snapshot = PerformanceAnalyticsEngine.compute(
            todayEpochDay = today,
            dailyTargetMinutes = 480,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = revTasks,
            studyLogs = emptyList(),
            attempts = attempts,
            mockResults = mocks,
            mistakes = mistakes,
            allQuestions = questions
        )

        // Overall accuracy & average response time: (40 + 60 + 20 + 40) / 4 = 40.0s
        assertEquals(4, snapshot.totalQuestionsAttempted)
        assertEquals(2, snapshot.totalCorrectAnswers)
        assertEquals(2, snapshot.totalIncorrectAnswers)
        assertEquals(50, snapshot.overallAccuracyPercent)
        assertEquals(40.0f, snapshot.overallAvgResponseSeconds!!, 0.01f)

        // Revision completion: 1 of 2 = 50%
        assertEquals(2, snapshot.totalRevisionTasks)
        assertEquals(1, snapshot.completedRevisionTasks)
        assertEquals(50, snapshot.revisionCompletionPercent)

        // Subject-wise marks: EE had 1 correct (+1.0), 2 incorrect (-0.50) => +0.50 net marks
        val eeSubj = snapshot.subjectMetrics.first { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
        assertTrue(eeSubj.hasData)
        assertEquals(0.50f, eeSubj.netMarks, 0.001f)
        assertEquals(0.50f, eeSubj.negativeMarksDeducted, 0.001f)
        assertEquals(33, eeSubj.accuracyPercent)

        // Mistake notebook counts
        assertEquals(1, snapshot.activeMistakeCount)
        assertEquals(1, snapshot.resolvedMistakeCount)
        assertEquals(1, snapshot.repeatedMistakeCount)
        assertEquals(1, snapshot.activeRepeatedMistakeCount)

        // Weak areas & recommendations must put Electrical Machines #1 and exclude Basic EE (100% acc)
        assertTrue(snapshot.weakAreas.isNotEmpty())
        assertEquals("ee_05_machines", snapshot.weakAreas.first().topicId)
        assertFalse(snapshot.weakAreas.any { it.topicId == "ee_01_basic_ee" })

        assertTrue(snapshot.revisionRecommendations.isNotEmpty())
        assertEquals("ee_05_machines", snapshot.revisionRecommendations.first().topicId)
        assertEquals("Urgent Revision", snapshot.revisionRecommendations.first().priorityLabel)

        // Mock trend
        assertEquals(1, snapshot.mockScoreTrend.size)
        assertEquals(1.0f, snapshot.totalNegativeMarksLost, 0.001f)
    }
}
