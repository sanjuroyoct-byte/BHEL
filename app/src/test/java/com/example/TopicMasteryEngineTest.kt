package com.example

import com.example.data.backup.BackupRestoreManager
import com.example.data.backup.BhelBackupPayload
import com.example.data.mastery.MasteryActionType
import com.example.data.mastery.MasteryState
import com.example.data.mastery.TopicMasteryEngine
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.SyllabusSubtopicEntity
import com.example.data.model.SyllabusTopicEntity
import com.example.data.model.UserPreferences
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TopicMasteryEngineTest {

    private val baseNow = 1_760_000_000_000L
    private val oneDayMillis = 86_400_000L

    private fun sampleSubtopic(
        id: String = "ee_t1_s1",
        topicId: String = "ee_t1",
        isCompleted: Boolean = false,
        needsRevision: Boolean = false,
        isWeak: Boolean = false
    ) = SyllabusSubtopicEntity(
        id = id,
        topicId = topicId,
        subject = BhelSubjects.ELECTRICAL_ENGINEERING,
        title = "Ohm's Law & DC Circuits",
        sortOrder = 1,
        isCompleted = isCompleted,
        needsRevision = needsRevision,
        isWeak = isWeak
    )

    @Test
    fun fiveMasteryStates_transitionAccuratelyAcrossFullLifecycle() {
        val sub = sampleSubtopic()

        // 1. Not Started
        val s1 = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub,
            progress = null,
            unresolvedWeakConcepts = emptyList(),
            hasTopicPracticeAttempts = false,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.NOT_STARTED, s1.state)
        assertEquals(MasteryActionType.START_LESSON, s1.nextAction.type)
        assertEquals(1, s1.nextAction.targetStepNumber)

        // 2. Learning (started reading Steps 1-3, lesson not yet finished)
        val learningProgress = AiTeacherProgressEntity(
            subtopicId = sub.id,
            topicId = sub.topicId,
            subject = sub.subject,
            currentStep = 4,
            completedStepsCsv = "1,2,3",
            lastStudiedMillis = baseNow
        )
        val s2 = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub,
            progress = learningProgress,
            unresolvedWeakConcepts = emptyList(),
            hasTopicPracticeAttempts = false,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.LEARNING, s2.state)
        assertEquals(MasteryActionType.CONTINUE_LESSON, s2.nextAction.type)
        assertEquals(4, s2.nextAction.targetStepNumber)

        // 3. Practising (Lesson Steps 1-8 done, Concept Test not passed yet -> CANNOT be Mastered!)
        val lessonDoneProgress = learningProgress.copy(
            currentStep = 9,
            completedStepsCsv = "1,2,3,4,5,6,7,8",
            lessonCompleted = true
        )
        val s3 = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub.copy(isCompleted = true),
            progress = lessonDoneProgress,
            unresolvedWeakConcepts = emptyList(),
            hasTopicPracticeAttempts = false,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.PRACTISING, s3.state)
        assertEquals(MasteryActionType.TAKE_CONCEPT_TEST, s3.nextAction.type)
        assertEquals(9, s3.nextAction.targetStepNumber)

        // Still Practising after Concept Test passed (80%), before Mastery Test passed
        val conceptPassedProgress = lessonDoneProgress.copy(
            conceptTestPassed = true,
            conceptTestBestScorePercent = 80,
            conceptTestAttempts = 1
        )
        val s3b = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub.copy(isCompleted = true),
            progress = conceptPassedProgress,
            unresolvedWeakConcepts = emptyList(),
            hasTopicPracticeAttempts = false,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.PRACTISING, s3b.state)
        assertEquals(MasteryActionType.TAKE_MASTERY_TEST, s3b.nextAction.type)
        assertEquals(10, s3b.nextAction.targetStepNumber)

        // 4. Revision Due when student fails Mastery Test (<80%) and weak concept is flagged
        val failedMasteryProgress = conceptPassedProgress.copy(
            masteryTestPassed = false,
            masteryTestBestScorePercent = 60,
            masteryTestAttempts = 1,
            lastFailedConcept = "Series-Parallel Equivalent Resistance",
            needsReteachBeforeRetest = true
        )
        val weak = AiWeakConceptEntity(
            id = "ee_t1_s1__series_parallel",
            subtopicId = sub.id,
            topicId = sub.topicId,
            subject = sub.subject,
            conceptTitle = "Series-Parallel Equivalent Resistance",
            mistakeSummary = "Added parallel resistors directly instead of reciprocals",
            remedialTip = "Use 1/Req = 1/R1 + 1/R2",
            isResolved = false,
            lastUpdatedMillis = baseNow
        )
        val s4 = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub.copy(isCompleted = true, needsRevision = true),
            progress = failedMasteryProgress,
            unresolvedWeakConcepts = listOf(weak),
            hasTopicPracticeAttempts = true,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.REVISION_DUE, s4.state)
        assertEquals(MasteryActionType.RETEACH_WEAK_AND_RETEST, s4.nextAction.type)
        assertTrue(s4.nextAction.headline.contains("Series-Parallel"))

        // 5. Mastered ONLY after all 3 gates pass (>=80% Concept + >=80% Mastery), weak resolved, fresh retention
        val masteredProgress = conceptPassedProgress.copy(
            masteryTestPassed = true,
            masteryTestBestScorePercent = 80,
            masteryTestAttempts = 2,
            isMastered = true,
            needsReteachBeforeRetest = false,
            masteredAtMillis = baseNow,
            nextRetentionReviewMillis = TopicMasteryEngine.computeNextRetentionReviewMillis(baseNow, 0),
            lastStudiedMillis = baseNow
        )
        val s5 = TopicMasteryEngine.evaluateSubtopic(
            subtopic = sub.copy(isCompleted = true, needsRevision = false, isWeak = false),
            progress = masteredProgress,
            unresolvedWeakConcepts = emptyList(),
            hasTopicPracticeAttempts = true,
            nowMillis = baseNow
        )
        assertEquals(MasteryState.MASTERED, s5.state)
        assertEquals(MasteryActionType.MAINTAIN_RETENTION, s5.nextAction.type)
        assertTrue(s5.retentionPercent >= 80)
    }

    @Test
    fun strictThreeGateMastery_blocksMasteryIfAnyGateOrScoreIsBelow80() {
        // Missing lesson
        assertFalse(
            TopicMasteryEngine.meetsAllMasteryCriteria(
                lessonCompleted = false,
                conceptTestPassed = true,
                masteryTestScorePercent = 100,
                masteryTestPassed = true,
                unresolvedWeakCount = 0
            )
        )
        // Missing concept test
        assertFalse(
            TopicMasteryEngine.meetsAllMasteryCriteria(
                lessonCompleted = true,
                conceptTestPassed = false,
                masteryTestScorePercent = 100,
                masteryTestPassed = true,
                unresolvedWeakCount = 0
            )
        )
        // Mastery test 79% (< 80%)
        assertFalse(
            TopicMasteryEngine.meetsAllMasteryCriteria(
                lessonCompleted = true,
                conceptTestPassed = true,
                masteryTestScorePercent = 79,
                masteryTestPassed = true,
                unresolvedWeakCount = 0
            )
        )
        // Unresolved weak concept present
        assertFalse(
            TopicMasteryEngine.meetsAllMasteryCriteria(
                lessonCompleted = true,
                conceptTestPassed = true,
                masteryTestScorePercent = 100,
                masteryTestPassed = true,
                unresolvedWeakCount = 1
            )
        )
        // All 3 gates satisfied + 0 unresolved weak concepts -> TRUE
        assertTrue(
            TopicMasteryEngine.meetsAllMasteryCriteria(
                lessonCompleted = true,
                conceptTestPassed = true,
                masteryTestScorePercent = 80,
                masteryTestPassed = true,
                unresolvedWeakCount = 0
            )
        )
    }

    @Test
    fun antiRepetitionGuard_excludesRepeatedIdenticalQuestionsEvenWithFormattingTweaks() {
        val fp1 = TopicMasteryEngine.questionFingerprint("What is the SI unit of resistance?")
        val fp2 = TopicMasteryEngine.questionFingerprint("  what IS the si unit of resistance?!  ")
        assertEquals("Normalized fingerprints must match for cosmetically tweaked duplicates", fp1, fp2)

        // First attempt: 5 fresh questions, 3 correct (60% -> FAIL)
        val attempt1Questions = listOf(
            Triple("What is the SI unit of resistance?", "Resistance Unit", true),
            Triple("Calculate current if V = 10 V and R = 5 Ohm.", "Ohm's Law", true),
            Triple("Two 4 Ohm resistors in series give what total resistance?", "Series Resistors", true),
            Triple("Two 4 Ohm resistors in parallel give what total resistance?", "Parallel Resistors", false),
            Triple("What is power dissipated when I = 2 A and R = 3 Ohm?", "Power Formula", false)
        )
        val eval1 = TopicMasteryEngine.evaluateUniqueTest(attempt1Questions, previouslySeenHashes = emptySet())
        assertEquals(5, eval1.uniqueQuestionCount)
        assertEquals(0, eval1.repeatedIgnoredCount)
        assertEquals(60, eval1.scorePercent)
        assertFalse(eval1.passed)
        assertEquals(listOf("Parallel Resistors", "Power Formula"), eval1.missedConceptTags)

        // Second attempt tries to game mastery by repeating 3 old questions + only 2 fresh questions (all right)
        val seenHashes = eval1.newlySeenHashes
        val gamingAttempt = listOf(
            Triple("What is the SI unit of resistance?", "Resistance Unit", true), // REPEATED
            Triple("CALCULATE CURRENT IF V = 10 V AND R = 5 OHM", "Ohm's Law", true), // REPEATED (case/punct)
            Triple("Two 4 Ohm resistors in series give what total resistance?", "Series Resistors", true), // REPEATED
            Triple("Brand new Q4: If R = 6 Ohm and I = 3 A, find V.", "Ohm's Law", true), // FRESH
            Triple("Brand new Q5: Two 6 Ohm resistors in parallel give what Req?", "Parallel Resistors", true) // FRESH
        )
        val eval2 = TopicMasteryEngine.evaluateUniqueTest(gamingAttempt, previouslySeenHashes = seenHashes)
        assertEquals(3, eval2.repeatedIgnoredCount)
        assertEquals(2, eval2.uniqueQuestionCount)
        // Must NOT pass because only 2 unique questions (< MIN_UNIQUE_QUESTIONS_FOR_PASS = 4)
        assertFalse("Repeated questions must NEVER unlock mastery", eval2.passed)

        // Third attempt: 5 brand-new unique questions, 4 correct (80% -> PASS)
        val allSeenSoFar = seenHashes + eval2.newlySeenHashes
        val freshAttempt = listOf(
            Triple("Fresh Q1: Find power when V = 20 V and I = 2 A.", "Power", true),
            Triple("Fresh Q2: Conductance is the reciprocal of what quantity?", "Conductance", true),
            Triple("Fresh Q3: Three 9 Ohm resistors in parallel give what Req?", "Parallel Resistors", true),
            Triple("Fresh Q4: Energy consumed by 100 W lamp in 5 hours in kWh?", "Energy", true),
            Triple("Fresh Q5: Temperature coefficient of copper is positive or negative?", "Temp Coeff", false)
        )
        val eval3 = TopicMasteryEngine.evaluateUniqueTest(freshAttempt, previouslySeenHashes = allSeenSoFar)
        assertEquals(5, eval3.uniqueQuestionCount)
        assertEquals(0, eval3.repeatedIgnoredCount)
        assertEquals(80, eval3.scorePercent)
        assertTrue("4/5 (80%) on 5 fresh non-repeated questions must pass", eval3.passed)
    }

    @Test
    fun retentionDecay_automaticallyMovesOverdueMasteredSubtopicToRevisionDue() {
        val sub = sampleSubtopic(isCompleted = true)
        val masteredAt = baseNow
        val reviewAt3Days = TopicMasteryEngine.computeNextRetentionReviewMillis(masteredAt, retentionCheckCount = 0)
        assertEquals(masteredAt + 3 * oneDayMillis, reviewAt3Days)

        val progress = AiTeacherProgressEntity(
            subtopicId = sub.id,
            topicId = sub.topicId,
            subject = sub.subject,
            completedStepsCsv = "1,2,3,4,5,6,7,8,9,10",
            lessonCompleted = true,
            conceptTestPassed = true,
            conceptTestBestScorePercent = 100,
            masteryTestPassed = true,
            masteryTestBestScorePercent = 100,
            isMastered = true,
            masteredAtMillis = masteredAt,
            nextRetentionReviewMillis = reviewAt3Days,
            retentionCheckCount = 0,
            lastStudiedMillis = masteredAt
        )

        // Day 0 -> Mastered, ~100% retention
        val day0 = TopicMasteryEngine.evaluateSubtopic(sub, progress, emptyList(), true, nowMillis = masteredAt)
        assertEquals(MasteryState.MASTERED, day0.state)
        assertEquals(100, day0.retentionPercent)

        // Day 4 (past 3-day window) -> automatically Revision Due with decayed retention
        val day4 = TopicMasteryEngine.evaluateSubtopic(
            sub, progress, emptyList(), true, nowMillis = masteredAt + 4 * oneDayMillis
        )
        assertEquals(MasteryState.REVISION_DUE, day4.state)
        assertTrue(day4.isRetentionDue)
        assertTrue(day4.retentionPercent < day0.retentionPercent)
        assertEquals(MasteryActionType.RETENTION_REVISION_CHECK, day4.nextAction.type)

        // Higher retentionCheckCount increases stability (slower decay at Day 4)
        val reinforced = progress.copy(retentionCheckCount = 2)
        val retCount0 = TopicMasteryEngine.computeRetentionPercent(progress, masteredAt + 4 * oneDayMillis)
        val retCount2 = TopicMasteryEngine.computeRetentionPercent(reinforced, masteredAt + 4 * oneDayMillis)
        assertTrue("Spaced retention reviews must strengthen long-term retention", retCount2 > retCount0)
    }

    @Test
    fun computeAll_assignsValidStateAndNextRecommendedActionToEveryOfficialSyllabusTopicAndSubtopic() {
        val topics: List<SyllabusTopicEntity> = OfficialSyllabusSeed.officialTopics
        val subtopics: List<SyllabusSubtopicEntity> = OfficialSyllabusSeed.officialSubtopics

        val (subMap, topicMap, overall) = TopicMasteryEngine.computeAll(
            topics = topics,
            subtopics = subtopics,
            aiProgressList = emptyList(),
            weakConcepts = emptyList(),
            practiceAttempts = emptyList(),
            nowMillis = baseNow
        )

        assertEquals(subtopics.size, subMap.size)
        assertEquals(topics.size, topicMap.size)
        assertEquals(subtopics.size, overall.totalSubtopics)
        assertEquals(subtopics.size, overall.notStartedCount)
        assertNotNull(overall.topRecommendedAction)

        for (topic in topics) {
            val snap = requireNotNull(topicMap[topic.id]) { "Every topic must have a TopicMasterySnapshot" }
            val action = requireNotNull(snap.nextAction) { "Every topic must have a NextRecommendedAction" }
            assertTrue(action.buttonLabel.isNotBlank())
            assertTrue(action.headline.isNotBlank())
        }
    }

    @Test
    fun backupRestoreV3_roundTripsAllTopicMasteryFieldsAndSupportsV2LegacyJson() {
        val progress = AiTeacherProgressEntity(
            subtopicId = "ee_t2_s1",
            topicId = "ee_t2",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            currentStep = 10,
            completedStepsCsv = "1,2,3,4,5,6,7,8,9,10",
            easyCorrectCount = 4,
            easyAttemptedCount = 5,
            examCorrectCount = 5,
            examAttemptedCount = 5,
            understandingConfirmed = true,
            isMastered = true,
            lastStudiedMillis = baseNow,
            lessonCompleted = true,
            conceptTestPassed = true,
            conceptTestBestScorePercent = 80,
            conceptTestAttempts = 1,
            masteryTestPassed = true,
            masteryTestBestScorePercent = 100,
            masteryTestAttempts = 2,
            seenQuestionHashesCsv = "a1b2c3d4e5f60708,1122334455667788",
            recentQuestionStemsSerialized = "Q1 stem||Q2 stem",
            masteredAtMillis = baseNow,
            nextRetentionReviewMillis = baseNow + 7 * oneDayMillis,
            retentionCheckCount = 1,
            lastFailedConcept = "",
            needsReteachBeforeRetest = false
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
            aiWeakConcepts = emptyList()
        )

        assertEquals(3, BhelBackupPayload.CURRENT_SCHEMA_VERSION)
        val json = BackupRestoreManager.serializeToJson(payload)
        val restored = BackupRestoreManager.deserializeFromJson(json).getOrThrow()
        assertEquals(progress, restored.aiTeacherProgress.first())

        // Legacy v2 backup (without new mastery columns) still deserializes cleanly with safe defaults
        val v2Json = """
            {
              "signature": "BHEL_ST_2027_PREP_BACKUP",
              "schemaVersion": 2,
              "exportedAtMillis": 1750000000000,
              "preferences": { "candidateName": "V2 User", "dailyTargetMinutes": 480 },
              "topicProgress": [],
              "subtopicProgress": [],
              "studyBlocks": [],
              "plannerTasks": [],
              "practiceAttempts": [],
              "mockTestResults": [],
              "studySessionLogs": [],
              "mistakeNotes": [],
              "aiTeacherProgress": [
                {
                  "subtopicId": "ee_t1_s1",
                  "topicId": "ee_t1",
                  "subject": "Electrical Engineering",
                  "currentStep": 5,
                  "completedStepsCsv": "1,2,3,4",
                  "easyCorrectCount": 0,
                  "easyAttemptedCount": 0,
                  "examCorrectCount": 0,
                  "examAttemptedCount": 0,
                  "wrongAnswerCount": 0,
                  "remedialSolvedCount": 0,
                  "understandingConfirmed": false,
                  "isMastered": false,
                  "lastStudiedMillis": 1750000000000
                }
              ],
              "aiWeakConcepts": []
            }
        """.trimIndent()
        val v2Restored = BackupRestoreManager.deserializeFromJson(v2Json).getOrThrow()
        assertEquals(1, v2Restored.aiTeacherProgress.size)
        assertFalse(v2Restored.aiTeacherProgress.first().masteryTestPassed)
        assertEquals("", v2Restored.aiTeacherProgress.first().seenQuestionHashesCsv)
    }
}
