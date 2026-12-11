package com.example

import com.example.data.analytics.PerformanceAnalyticsEngine
import com.example.data.exam.ExamScoringEngine
import com.example.data.learning.LearningContentEngine
import com.example.data.model.BhelSubjects
import com.example.data.model.UserPreferences
import com.example.data.planner.StudyPlannerEngine
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import com.example.ui.BhelPrepViewModel
import com.example.ui.screens.shortSubjectLabel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

/**
 * Step 8 Senior QA Engineer End-to-End Audit Suite.
 * Programmatically verifies syllabus completeness, zero fake progress/scores,
 * zero duplicate or fabricated official BHEL questions, blueprint paper generation,
 * scoring & serialization math, and UI formatting helpers.
 */
class Step8QaAuditTest {

    private val topics = OfficialSyllabusSeed.officialTopics
    private val subtopics = OfficialSyllabusSeed.officialSubtopics
    private val allQuestions = BhelSeedContent.questionBank

    // Check #1: Every syllabus topic and subtopic is present
    @Test
    fun `qa_01_completeOfficialSyllabusTopicsAndSubtopicsPresent`() {
        assertEquals(4, topics.map { it.subject }.distinct().size)
        assertEquals(11, topics.count { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING })
        assertEquals(7, topics.count { it.subject == BhelSubjects.REASONING })
        assertEquals(5, topics.count { it.subject == BhelSubjects.ENGLISH })
        assertEquals(5, topics.count { it.subject == BhelSubjects.GENERAL_KNOWLEDGE })
        assertEquals(28, topics.size)

        // Exact subtopic counts: 122 EE + 19 Reasoning + 13 English + 11 GK = 165 total
        assertEquals(122, subtopics.count { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING })
        assertEquals(165, subtopics.size)
        assertEquals("Subtopic IDs must be 100% unique", subtopics.size, subtopics.map { it.id }.toSet().size)

        // Every single subtopic maps to a valid topic and has a complete 9-part lesson
        val topicsById = topics.associateBy { it.id }
        subtopics.forEach { sub ->
            val parent = requireNotNull(topicsById[sub.topicId]) { "Orphan subtopic: ${sub.id}" }
            val lesson = LearningContentEngine.getLessonForSubtopic(sub, parent)
            assertTrue("Missing explanation for ${sub.id}", lesson.beginnerExplanation.isNotEmpty())
            assertTrue("Missing definitions for ${sub.id}", lesson.definitions.isNotEmpty())
            assertTrue("Missing formulas for ${sub.id}", lesson.formulas.isNotEmpty())
            assertTrue("Missing numericals for ${sub.id}", lesson.solvedNumericals.isNotEmpty())
            assertTrue("Missing exam points for ${sub.id}", lesson.examPoints.isNotEmpty())
            assertTrue("Missing common mistakes for ${sub.id}", lesson.commonMistakes.isNotEmpty())
            assertTrue("Missing practice MCQs for ${sub.id}", lesson.practiceMcqs.isNotEmpty())
            assertTrue("Missing short revision notes for ${sub.id}", lesson.shortRevisionNotes.isNotEmpty())
        }
    }

    // Check #8: Zero fake progress, zero fake scores, zero fake pre-seeded weak/revision flags
    @Test
    fun `qa_02_freshInstallHasZeroFakeProgressScoresOrWeakFlags`() {
        assertTrue("No topic may start with fake progress", topics.all { it.progressPercent == 0 })
        assertTrue("No topic may start pre-flagged as weak", topics.none { it.isWeak })
        assertTrue("No topic may start pre-flagged as revision due", topics.none { it.needsRevision })

        assertTrue("No subtopic may start completed", subtopics.none { it.isCompleted })
        assertTrue("No subtopic may start pre-flagged as weak", subtopics.none { it.isWeak })
        assertTrue("No subtopic may start pre-flagged as revision due", subtopics.none { it.needsRevision })

        assertTrue("No default study block may start completed", BhelSeedContent.defaultStudyBlocks.none { it.isCompleted })
        assertEquals(
            "Default beginner topic must be Topic 1 (Basic Electrical Engineering)",
            "ee_01_basic_ee",
            UserPreferences().lastTopicId
        )

        val emptyAnalytics = PerformanceAnalyticsEngine.compute(
            todayEpochDay = 20500L,
            dailyTargetMinutes = 480,
            topics = topics,
            subtopics = subtopics,
            plannerTasks = StudyPlannerEngine.generateFullTimetable(topics, subtopics, 480),
            studyLogs = emptyList(),
            attempts = emptyList(),
            mockResults = emptyList(),
            mistakes = emptyList(),
            allQuestions = allQuestions
        )
        assertEquals(0f, emptyAnalytics.todayStudyHours, 0.001f)
        assertEquals(0, emptyAnalytics.overallSyllabusPercent)
        assertEquals(0, emptyAnalytics.totalMocksTaken)
        assertEquals(0, emptyAnalytics.activeMistakeCount)
        assertTrue("Fresh install must have 0 weak areas", emptyAnalytics.weakAreas.isEmpty())
        assertTrue("Fresh install must have 0 revision recommendations", emptyAnalytics.revisionRecommendations.isEmpty())
        assertTrue("Fresh install must have 0 mock trend points", emptyAnalytics.mockScoreTrend.isEmpty())
    }

    // Check #7: No duplicate or fabricated official BHEL questions
    @Test
    fun `qa_03_questionBankHas150UniqueNonFabricatedQuestionsMatchingBhelPattern`() {
        assertEquals(150, allQuestions.size)
        assertEquals(100, allQuestions.count { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING })
        assertEquals(20, allQuestions.count { it.subject == BhelSubjects.REASONING })
        assertEquals(10, allQuestions.count { it.subject == BhelSubjects.GENERAL_KNOWLEDGE })
        assertEquals(20, allQuestions.count { it.subject == BhelSubjects.ENGLISH })

        // Unique IDs
        val ids = allQuestions.map { it.id }
        assertEquals("Duplicate question IDs detected", ids.size, ids.toSet().size)

        // Unique normalized question stems (zero duplicate prompts)
        val normalizedPrompts = allQuestions.map { q ->
            q.question.lowercase(Locale.US).replace(Regex("[^a-z0-9]+"), " ").trim()
        }
        val duplicatePrompts = normalizedPrompts.groupingBy { it }.eachCount().filter { it.value > 1 }
        assertTrue("Duplicate question stems detected: $duplicatePrompts", duplicatePrompts.isEmpty())

        // Valid options, correctIndex, explanation, topicId, and zero fabricated PYQ claims
        val validTopicIds = topics.map { it.id }.toSet()
        val forbiddenPhrases = listOf(
            "official bhel paper",
            "bhel 2024 pyq",
            "bhel 2023 pyq",
            "bhel 2022 pyq",
            "bhel 2019 pyq",
            "asked in bhel",
            "official previous year"
        )
        allQuestions.forEach { q ->
            assertTrue("Invalid topicId ${q.topicId} on ${q.id}", q.topicId in validTopicIds)
            assertEquals("Must have 4 options on ${q.id}", 4, q.options.size)
            assertTrue("Blank option on ${q.id}", q.options.all { it.isNotBlank() })
            assertEquals("Duplicate options on ${q.id}", 4, q.options.map { it.trim().lowercase(Locale.US) }.toSet().size)
            assertTrue("correctIndex out of bounds on ${q.id}", q.correctIndex in 0..3)
            assertTrue("Blank explanation on ${q.id}", q.explanation.isNotBlank())

            val combined = "${q.question} ${q.explanation} ${q.difficulty}".lowercase(Locale.US)
            forbiddenPhrases.forEach { phrase ->
                assertFalse("Fabricated official PYQ phrase '$phrase' found in ${q.id}", phrase in combined)
            }
        }
    }

    // Check #4, #5, #6: Every Mock Blueprint builds exact duplicate-free paper + exact scoring & review round-trip
    @Test
    fun `qa_04_everyMockBlueprintBuildsValidDuplicateFreePaperAndScoresAccurately`() {
        val blueprints = BhelSeedContent.mockTestBlueprints
        assertTrue("Expected full, mixed, and topic-wise mock blueprints", blueprints.size >= 15)

        blueprints.forEach { bp ->
            val paper = ExamScoringEngine.buildExamPaper(bp, allQuestions)
            assertEquals("Paper size mismatch for ${bp.id}", bp.questionCount, paper.size)
            assertEquals("Duplicate questions in paper ${bp.id}", paper.size, paper.map { it.id }.toSet().size)

            bp.sectionQuotas?.forEach { (subject, expectedCount) ->
                assertEquals(
                    "Section quota mismatch for ${bp.id} / $subject",
                    expectedCount,
                    paper.count { it.subject == subject }
                )
            }
        }

        // Full 150Q Mock scoring & answer/review persistence serialization check
        val fullBp = blueprints.first { it.id == "full_bhel_150" }
        assertEquals(150, fullBp.questionCount)
        assertEquals(120, fullBp.durationMinutes)
        val fullPaper = ExamScoringEngine.buildExamPaper(fullBp, allQuestions)

        // Simulate: 92 correct, 28 incorrect, 30 unanswered -> net = 92 - (28 * 0.25) = 85.00
        val answers = mutableMapOf<String, Int>()
        fullPaper.forEachIndexed { idx, q ->
            when {
                idx < 92 -> answers[q.id] = q.correctIndex
                idx < 120 -> answers[q.id] = (q.correctIndex + 1) % 4
            }
        }
        val marked = setOf(fullPaper[0].id, fullPaper[119].id, fullPaper[149].id)

        val eval = ExamScoringEngine.evaluate(
            questions = fullPaper,
            answers = answers,
            positiveMark = 1.0f,
            negativeMark = 0.25f
        )
        assertEquals(150, eval.totalQuestions)
        assertEquals(92, eval.correctCount)
        assertEquals(28, eval.incorrectCount)
        assertEquals(30, eval.unansweredCount)
        assertEquals(7.00f, eval.negativeMarksDeducted, 0.001f)
        assertEquals(85.00f, eval.netScore, 0.001f)
        assertEquals(150.0f, eval.maxScore, 0.001f)
        assertEquals(77, eval.accuracyPercent) // 92/120 = 76.67% -> 77%

        // Section sum must equal overall score
        assertEquals(eval.netScore, eval.sectionBreakdowns.sumOf { it.netScore.toDouble() }.toFloat(), 0.001f)
        assertEquals(150, eval.sectionBreakdowns.sumOf { it.totalQuestions })

        // Verify saved review snapshot round-trip
        val idsStr = ExamScoringEngine.serializeIdList(fullPaper.map { it.id })
        val ansStr = ExamScoringEngine.serializeAnswers(answers)
        val revStr = ExamScoringEngine.serializeIdList(marked)

        assertEquals(fullPaper.map { it.id }, ExamScoringEngine.deserializeIdList(idsStr))
        assertEquals(answers, ExamScoringEngine.deserializeAnswers(ansStr))
        assertEquals(marked, ExamScoringEngine.deserializeIdList(revStr).toSet())
    }

    // Check #5 & #9: Timer formatting & mobile-compact subject labels
    @Test
    fun `qa_05_examClockFormattingAndShortSubjectLabels`() {
        assertEquals("02:00:00", BhelPrepViewModel.formatExamClock(7200))
        assertEquals("05:00", BhelPrepViewModel.formatExamClock(300))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(0))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(-15))

        assertEquals("Electrical", shortSubjectLabel(BhelSubjects.ELECTRICAL_ENGINEERING))
        assertEquals("Reasoning", shortSubjectLabel(BhelSubjects.REASONING))
        assertEquals("English", shortSubjectLabel(BhelSubjects.ENGLISH))
        assertEquals("GK", shortSubjectLabel(BhelSubjects.GENERAL_KNOWLEDGE))
    }
}
