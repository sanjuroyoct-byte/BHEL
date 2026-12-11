package com.example

import com.example.data.ai.AiTeacherResponseParser
import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.BhelBackupPayload
import com.example.data.model.AiLessonStep
import com.example.data.model.AiTeacherAction
import com.example.data.model.AiTeacherMasteryRules
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.UserPreferences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AiTeacherEngineTest {

    @Test
    fun lessonWorkflow_hasExactly10OrderedSteps_and7RequiredTeacherButtons() {
        val steps = AiLessonStep.entries
        assertEquals(10, steps.size)
        steps.forEachIndexed { idx, step ->
            assertEquals(idx + 1, step.stepNumber)
            assertEquals(step, AiLessonStep.fromNumber(idx + 1))
        }
        assertFalse(AiLessonStep.WHAT_IS_IT.isQuizStep)
        assertFalse(AiLessonStep.REVISION_NOTES.isQuizStep)
        assertTrue(AiLessonStep.EASY_QUESTIONS.isQuizStep)
        assertTrue(AiLessonStep.EXAM_QUESTIONS.isQuizStep)

        val actionLabels = AiTeacherAction.entries.map { it.label }
        assertEquals(
            listOf(
                "Explain Again",
                "Give Simple Example",
                "Show Diagram",
                "Explain Formula",
                "Give More Problems",
                "Start Test",
                "Revise This Topic"
            ),
            actionLabels
        )
    }

    @Test
    fun masteryRules_blocksMasteryUntilUnderstandingDemonstratedAndConfirmed() {
        val base = AiTeacherProgressEntity(
            subtopicId = "ee_t1_s1",
            topicId = "ee_t1",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            currentStep = 10,
            completedStepsCsv = "1,2,3,4,5,6,7,8",
            easyAttemptedCount = 3,
            easyCorrectCount = 3,
            examAttemptedCount = 5,
            examCorrectCount = 5
        )
        // Step 9 incomplete -> blocked
        assertFalse(AiTeacherMasteryRules.hasDemonstratedUnderstanding(base, 0))
        assertFalse(AiTeacherMasteryRules.canMarkMastered(base, 0, studentConfirmedUnderstanding = true))
        assertNotNull(AiTeacherMasteryRules.masteryGateMessage(base, 0))

        // Step 9 & 10 complete with high score, but unresolved weak concept -> blocked
        val withWeak = base.copy(easyAttemptedCount = 5, easyCorrectCount = 4)
        assertFalse(AiTeacherMasteryRules.hasDemonstratedUnderstanding(withWeak, unresolvedWeakConceptsCount = 1))
        assertFalse(AiTeacherMasteryRules.canMarkMastered(withWeak, unresolvedWeakConceptsCount = 1, studentConfirmedUnderstanding = true))

        // High score & 0 weak concepts, but student did NOT confirm -> still blocked (never auto-master)
        assertTrue(AiTeacherMasteryRules.hasDemonstratedUnderstanding(withWeak, unresolvedWeakConceptsCount = 0))
        assertFalse(AiTeacherMasteryRules.canMarkMastered(withWeak, unresolvedWeakConceptsCount = 0, studentConfirmedUnderstanding = false))

        // High score + 0 weak concepts + explicit confirmation -> mastered!
        assertTrue(AiTeacherMasteryRules.canMarkMastered(withWeak, unresolvedWeakConceptsCount = 0, studentConfirmedUnderstanding = true))
        assertNull(AiTeacherMasteryRules.masteryGateMessage(withWeak, unresolvedWeakConceptsCount = 0))

        // Strict 80% Mastery Rule: 3/5 (60%) MUST NOT unlock mastery even if remedial follow-ups were solved —
        // student must be re-taught and pass a brand-new Mastery Test with >= 80%.
        val failedMastery = base.copy(
            easyAttemptedCount = 5,
            easyCorrectCount = 4,
            conceptTestPassed = true,
            conceptTestBestScorePercent = 80,
            examAttemptedCount = 5,
            examCorrectCount = 3,
            masteryTestPassed = false,
            masteryTestBestScorePercent = 60,
            wrongAnswerCount = 2,
            remedialSolvedCount = 2,
            needsReteachBeforeRetest = true
        )
        assertFalse(AiTeacherMasteryRules.canMarkMastered(failedMastery, unresolvedWeakConceptsCount = 0, studentConfirmedUnderstanding = true))

        // After re-teach + passing a brand-new Mastery Test with >= 80% -> unlocks mastery!
        val passedAfterReteach = failedMastery.copy(
            examCorrectCount = 4,
            masteryTestPassed = true,
            masteryTestBestScorePercent = 80,
            needsReteachBeforeRetest = false
        )
        assertTrue(AiTeacherMasteryRules.canMarkMastered(passedAfterReteach, unresolvedWeakConceptsCount = 0, studentConfirmedUnderstanding = true))
    }

    @Test
    fun responseParser_parsesStep9AndStep10Questions_withPracticeBadges() {
        val sampleJson = """
            {
              "questions": [
                {
                  "question": "What is the SI unit of electrical resistance?",
                  "options": ["Volt", "Ampere", "Ohm", "Watt"],
                  "correctIndex": 2,
                  "conceptTag": "Ohm's Law Units",
                  "explanation": "Resistance opposes current and is measured in Ohms."
                },
                {
                  "question": "If V = 12 V and R = 4 Ohm, what is current I?",
                  "options": ["2 A", "3 A", "4 A", "48 A"],
                  "correctIndex": 1,
                  "conceptTag": "Ohm's Law Calculation",
                  "explanation": "I = V / R = 12 / 4 = 3 A."
                }
              ]
            }
        """.trimIndent()

        val easy = AiTeacherResponseParser.parseQuestionSet(sampleJson, isExamLevel = false, subtopicId = "ee_t1_s1")
        assertEquals(2, easy.size)
        assertEquals("Beginner Practice Question", easy[0].badgeLabel)
        assertEquals(2, easy[0].correctIndex)
        assertEquals("Ohm's Law Units", easy[0].conceptTag)

        val exam = AiTeacherResponseParser.parseQuestionSet(sampleJson, isExamLevel = true, subtopicId = "ee_t1_s1")
        assertEquals(2, exam.size)
        assertEquals("Exam-Style Practice Question", exam[0].badgeLabel)
        assertFalse(exam[0].badgeLabel.contains("Previous Year", ignoreCase = true))
    }

    @Test
    fun responseParser_parsesAdaptiveRemedialLesson_andRejectsIncompletePayload() {
        val validRemedialJson = """
            {
              "weakConceptTitle": "KCL at a Node",
              "differentExplanation": "Think of a water pipe junction: total water entering must equal total water leaving.",
              "newSimpleExample": "If 5 A and 3 A enter a node, then 8 A must leave the node.",
              "remedialTip": "Sum of incoming currents = Sum of outgoing currents.",
              "similarQuestion": {
                "question": "If 4 A and 6 A enter a node, how much current leaves through the single outgoing branch?",
                "options": ["2 A", "10 A", "24 A", "5 A"],
                "correctIndex": 1,
                "explanation": "4 A + 6 A = 10 A leaving the node."
              }
            }
        """.trimIndent()

        val remedial = AiTeacherResponseParser.parseRemedialLesson(validRemedialJson, subtopicId = "ee_t1_s2")
        assertEquals("KCL at a Node", remedial.weakConceptTitle)
        assertTrue(remedial.differentExplanation.contains("water pipe"))
        assertEquals(1, remedial.similarQuestion.correctIndex)
        assertEquals("Similar Practice Check", remedial.similarQuestion.badgeLabel)

        val brokenJson = """{"weakConceptTitle": "Incomplete"}"""
        var threw = false
        try {
            AiTeacherResponseParser.parseRemedialLesson(brokenJson, subtopicId = "ee_t1_s2")
        } catch (_: IllegalStateException) {
            threw = true
        }
        assertTrue("Incomplete remedial JSON must throw IllegalStateException", threw)
    }

    @Test
    fun backupRestoreV2_roundTripsAiTeacherProgressAndWeakConcepts_andSupportsV1Backups() {
        val progress = AiTeacherProgressEntity(
            subtopicId = "ee_t1_s1",
            topicId = "ee_t1",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            currentStep = 9,
            completedStepsCsv = "1,2,3,4,5,6,7,8",
            easyCorrectCount = 4,
            easyAttemptedCount = 5,
            examCorrectCount = 0,
            examAttemptedCount = 0,
            wrongAnswerCount = 1,
            remedialSolvedCount = 1,
            understandingConfirmed = false,
            isMastered = false,
            lastStudiedMillis = 1_750_000_000_000L
        )
        val weak = AiWeakConceptEntity(
            id = AiTeacherMasteryRules.buildWeakConceptId("ee_t1_s1", "KCL at a Node"),
            subtopicId = "ee_t1_s1",
            topicId = "ee_t1",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            conceptTitle = "KCL at a Node",
            mistakeSummary = "Missed node current sign convention",
            remedialTip = "Incoming = Outgoing",
            mistakeCount = 2,
            isResolved = false,
            lastUpdatedMillis = 1_750_000_000_123L
        )

        val payload = BackupRestoreManager.buildPayload(
            preferences = UserPreferences(candidateName = "Sanju"),
            topics = emptyList(),
            subtopics = emptyList(),
            studyBlocks = emptyList(),
            plannerTasks = emptyList(),
            practiceAttempts = emptyList(),
            mockResults = emptyList(),
            studyLogs = emptyList(),
            mistakeNotes = emptyList(),
            aiTeacherProgress = listOf(progress),
            aiWeakConcepts = listOf(weak)
        )

        assertEquals(BhelBackupPayload.CURRENT_SCHEMA_VERSION, payload.schemaVersion)
        val json = BackupRestoreManager.serializeToJson(payload)
        val restored = BackupRestoreManager.deserializeFromJson(json).getOrThrow()

        assertEquals(1, restored.aiTeacherProgress.size)
        assertEquals(progress, restored.aiTeacherProgress.first())
        assertEquals(1, restored.aiWeakConcepts.size)
        assertEquals(weak, restored.aiWeakConcepts.first())

        // Backwards compatibility: v1 JSON without aiTeacherProgress / aiWeakConcepts keys
        val v1Json = """
            {
              "signature": "BHEL_ST_2027_PREP_BACKUP",
              "schemaVersion": 1,
              "exportedAtMillis": 1750000000000,
              "preferences": { "candidateName": "Legacy User", "dailyTargetMinutes": 480 },
              "topicProgress": [],
              "subtopicProgress": [],
              "studyBlocks": [],
              "plannerTasks": [],
              "practiceAttempts": [],
              "mockTestResults": [],
              "studySessionLogs": [],
              "mistakeNotes": []
            }
        """.trimIndent()
        val v1Restored = BackupRestoreManager.deserializeFromJson(v1Json).getOrThrow()
        assertEquals("Legacy User", v1Restored.preferences.candidateName)
        assertTrue(v1Restored.aiTeacherProgress.isEmpty())
        assertTrue(v1Restored.aiWeakConcepts.isEmpty())
    }
}
