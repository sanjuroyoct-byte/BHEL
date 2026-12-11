package com.example

import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.MockSubmissionGuard
import com.example.data.cloud.CloudSyncRepository
import com.example.data.model.BhelSubjects
import com.example.data.model.MistakeNoteEntity
import com.example.data.model.MockTestResultEntity
import com.example.data.model.PlannerTaskEntity
import com.example.data.model.PracticeAttemptEntity
import com.example.data.model.StudyBlockEntity
import com.example.data.model.StudySessionLogEntity
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import com.example.ui.BhelPrepViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Stage7ReliabilityTest {

    @Test
    fun backupRestoreRoundTrip_preservesAllStudentProgressFields() {
        val prefs = UserPreferences(
            themeMode = ThemeMode.DARK,
            candidateName = "Arjun Electrical",
            targetExamEpochDay = 20860L,
            dailyTargetMinutes = 480,
            lastTopicId = "ee_05_machines",
            plannerStartEpochDay = 20400L
        )
        val topics = listOf(
            SyllabusTopicEntity(
                id = "ee_01_basic",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicNumber = 1,
                title = "Basic Electrical Engineering",
                questionWeightLabel = "10 Qs",
                weightagePercent = 10,
                isTechnical = true,
                progressPercent = 75,
                isWeak = false,
                needsRevision = true,
                summary = "D.C. circuits, Capacitors",
                keyConceptsSerialized = "Ohm's Law||KVL",
                formulasSerialized = "V = IR",
                lastStudiedMillis = 1_750_000_000_000L
            )
        )
        val subtopics = listOf(
            SyllabusSubtopicEntity(
                id = "ee_01_sub_02",
                topicId = "ee_01_basic",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                sortOrder = 2,
                title = "D.C. circuits",
                isCompleted = true,
                needsRevision = true,
                isWeak = false,
                isBookmarked = true,
                personalNotes = "Remember KVL loop sign convention and Thevenin Rth.",
                lastUpdatedMillis = 1_750_000_100_000L
            )
        )
        val blocks = listOf(
            StudyBlockEntity(
                id = 1,
                timeSlot = "06:00 - 08:00",
                title = "DC Circuits Revision",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = "ee_01_basic",
                durationMinutes = 120,
                blockType = "CONCEPT",
                isCompleted = true,
                sortOrder = 1
            )
        )
        val plannerTasks = listOf(
            PlannerTaskEntity(
                id = "day01_task01",
                dayNumber = 1,
                sortOrder = 1,
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = "ee_01_basic",
                topicTitle = "Basic Electrical Engineering",
                subtopicId = "ee_01_sub_02",
                subtopicTitle = "D.C. circuits",
                durationMinutes = 90,
                taskType = "CORE_STUDY",
                spacedLabel = "Day 1",
                isCompleted = true,
                testScoreCorrect = 8,
                testScoreTotal = 10,
                revisionStatus = "REVISED",
                isRescheduled = false,
                lastUpdatedMillis = 1_750_000_200_000L
            )
        )
        val attempts = listOf(
            PracticeAttemptEntity(
                id = 1,
                questionId = "q_ee_01",
                topicId = "ee_01_basic",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                selectedOptionIndex = 2,
                isCorrect = true,
                timestampMillis = 1_750_000_300_000L,
                responseTimeSeconds = 32,
                dayKey = "2026-12-10",
                source = "PRACTICE"
            )
        )
        val mocks = listOf(
            MockTestResultEntity(
                id = 1,
                attemptKey = "attempt_abc123xyz789",
                testId = "mock_full_150_a",
                testTitle = "BHEL ST Full Mock Test 1",
                totalQuestions = 150,
                correctCount = 104,
                wrongCount = 20,
                unattemptedCount = 26,
                netScore = 99.0f,
                maxScore = 150.0f,
                accuracyPercent = 84,
                durationSeconds = 6840,
                dayKey = "2026-12-10",
                timestampMillis = 1_750_000_400_000L,
                negativeMarksDeducted = 5.0f,
                questionIdsSerialized = "q1,q2",
                answersSerialized = "q1:0,q2:1",
                markedForReviewSerialized = "q2",
                autoSubmitted = false
            )
        )
        val logs = listOf(
            StudySessionLogEntity(
                id = 1,
                dayKey = "2026-12-10",
                epochDay = 20430L,
                minutesStudied = 90,
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                topicId = "ee_01_basic",
                source = "PLANNER_TASK",
                referenceId = "day01_task01",
                timestampMillis = 1_750_000_500_000L
            )
        )
        val mistakes = listOf(
            MistakeNoteEntity(
                questionId = "q_ee_09",
                topicId = "ee_05_machines",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                wrongCount = 2,
                retestCorrectCount = 1,
                lastWrongOptionIndex = 3,
                isResolved = false,
                personalNote = "Check synchronous speed formula Ns = 120f/P",
                lastMistakeDayKey = "2026-12-10",
                lastMistakeMillis = 1_750_000_600_000L,
                lastRetestedMillis = 1_750_000_700_000L
            )
        )

        val payload = BackupRestoreManager.buildPayload(
            preferences = prefs,
            topics = topics,
            subtopics = subtopics,
            studyBlocks = blocks,
            plannerTasks = plannerTasks,
            practiceAttempts = attempts,
            mockResults = mocks,
            studyLogs = logs,
            mistakeNotes = mistakes
        )

        val json = BackupRestoreManager.serializeToJson(payload)
        val parsedResult = BackupRestoreManager.deserializeFromJson(json)
        assertTrue("Valid backup JSON must deserialize cleanly", parsedResult.isSuccess)

        val restored = parsedResult.getOrThrow()
        assertEquals(ThemeMode.DARK, restored.preferences.themeMode)
        assertEquals("Arjun Electrical", restored.preferences.candidateName)
        assertEquals(480, restored.preferences.dailyTargetMinutes)
        assertEquals(1, restored.subtopicProgress.size)
        assertTrue(restored.subtopicProgress.first().isCompleted)
        assertTrue(restored.subtopicProgress.first().isBookmarked)
        assertEquals(
            "Remember KVL loop sign convention and Thevenin Rth.",
            restored.subtopicProgress.first().personalNotes
        )
        assertEquals(1, restored.plannerTasks.size)
        assertEquals(8, restored.plannerTasks.first().testScoreCorrect)
        assertEquals(10, restored.plannerTasks.first().testScoreTotal)
        assertEquals(1, restored.mockTestResults.size)
        assertEquals("attempt_abc123xyz789", restored.mockTestResults.first().attemptKey)
        assertEquals(99.0f, restored.mockTestResults.first().netScore, 0.001f)
        assertEquals(5.0f, restored.mockTestResults.first().negativeMarksDeducted, 0.001f)
        assertEquals(1, restored.mistakeNotes.size)
        assertEquals(2, restored.mistakeNotes.first().wrongCount)
    }

    @Test
    fun backupRestore_rejectsMalformedOrForeignJsonSafely() {
        assertTrue(BackupRestoreManager.deserializeFromJson("").isFailure)
        assertTrue(BackupRestoreManager.deserializeFromJson("not-json-at-all").isFailure)
        assertTrue(
            BackupRestoreManager.deserializeFromJson("""{"signature":"OTHER_APP","schemaVersion":1}""").isFailure
        )
        assertTrue(
            BackupRestoreManager.deserializeFromJson(
                """{"signature":"BHEL_ST_2027_PREP_BACKUP","schemaVersion":99,"preferences":{}}"""
            ).isFailure
        )
    }

    @Test
    fun mockSubmissionGuard_blocksDuplicateAndInFlightSubmissions() {
        val guard = MockSubmissionGuard()

        assertFalse("Blank attemptKey must be rejected", guard.tryAcquire(""))
        assertTrue("First submission for attemptKey must succeed", guard.tryAcquire("attempt_1"))
        assertFalse("Rapid double-tap with same attemptKey must be blocked", guard.tryAcquire("attempt_1"))
        assertFalse("Concurrent different attemptKey while inFlight must be blocked", guard.tryAcquire("attempt_2"))

        guard.releaseInFlight()
        assertFalse("Already committed attemptKey must remain permanently blocked", guard.tryAcquire("attempt_1"))
        assertTrue("Committed status must be tracked", guard.isCommitted("attempt_1"))
        assertTrue("New distinct attemptKey after release must succeed", guard.tryAcquire("attempt_2"))
    }

    @Test
    fun timerFormatting_formatsFullExamAndFocusClocksAccurately() {
        assertEquals("02:00:00", BhelPrepViewModel.formatExamClock(120 * 60))
        assertEquals("01:05:09", BhelPrepViewModel.formatExamClock(3909))
        assertEquals("59:59", BhelPrepViewModel.formatExamClock(3599))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(0))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(-25))
        assertEquals("45:00", BhelPrepViewModel.formatDurationClock(45 * 60))
        assertEquals("00:00", BhelPrepViewModel.formatDurationClock(-10))
    }

    @Test
    fun sanitizeDocId_enforcesFirestoreSafePatternAndLengthBounds() {
        val regex = Regex("^[a-zA-Z0-9_\\-]{1,120}$")
        val messy = "ee/01 basic:subtopic #2?foo=bar&baz=1"
        val sanitized = CloudSyncRepository.sanitizeDocId(messy)
        assertTrue("Sanitized ID '$sanitized' must match Firestore rule pattern", regex.matches(sanitized))

        val huge = "a".repeat(250)
        val bounded = CloudSyncRepository.sanitizeDocId(huge)
        assertEquals(120, bounded.length)
        assertTrue(regex.matches(bounded))

        val emptyFallback = CloudSyncRepository.sanitizeDocId("")
        assertTrue(regex.matches(emptyFallback))
    }
}
