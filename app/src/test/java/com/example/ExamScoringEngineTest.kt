package com.example

import com.example.data.exam.ExamScoringEngine
import com.example.data.model.BhelSubjects
import com.example.data.model.MockTestCategory
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import com.example.ui.BhelPrepViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExamScoringEngineTest {

    @Test
    fun questionBank_matchesExactOfficialBhel150Pattern() {
        val bank = BhelSeedContent.questionBank
        assertEquals("Total question bank must be 150", 150, bank.size)

        val uniqueIds = bank.map { it.id }.toSet()
        assertEquals("Every question ID must be unique", 150, uniqueIds.size)

        assertEquals(100, bank.count { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING })
        assertEquals(20, bank.count { it.subject == BhelSubjects.REASONING })
        assertEquals(10, bank.count { it.subject == BhelSubjects.GENERAL_KNOWLEDGE })
        assertEquals(20, bank.count { it.subject == BhelSubjects.ENGLISH })

        val officialTopicIds = OfficialSyllabusSeed.officialTopics.map { it.id }.toSet()
        val eeOfficialTopicIds = OfficialSyllabusSeed.officialTopics
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .map { it.id }
            .toSet()

        bank.forEach { q ->
            assertTrue("Unknown topicId ${q.topicId}", q.topicId in officialTopicIds)
            assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
            assertTrue("Question ${q.id} correctIndex out of range", q.correctIndex in 0..3)
            assertTrue("Question ${q.id} text must not be blank", q.question.isNotBlank())
            assertTrue("Question ${q.id} explanation must not be blank", q.explanation.isNotBlank())
        }

        val coveredEeTopics = bank
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .map { it.topicId }
            .toSet()
        assertEquals("All 11 Electrical Engineering topics must be covered", eeOfficialTopicIds, coveredEeTopics)
    }

    @Test
    fun fullLengthBlueprint_assemblesExact150QuestionsAnd120Minutes() {
        val fullBlueprint = BhelSeedContent.mockTestBlueprints.first { it.id == "full_bhel_150" }
        assertEquals(MockTestCategory.FULL_MOCK, fullBlueprint.category)
        assertEquals(150, fullBlueprint.questionCount)
        assertEquals(120, fullBlueprint.durationMinutes)
        assertEquals(1.0f, fullBlueprint.positiveMark, 0.0001f)
        assertEquals(0.25f, fullBlueprint.negativeMark, 0.0001f)

        val paper = ExamScoringEngine.buildExamPaper(fullBlueprint, BhelSeedContent.questionBank)
        assertEquals(150, paper.size)
        assertEquals(150, paper.map { it.id }.toSet().size)

        // Verify section ordering: 1..100 EE, 101..120 Reasoning, 121..130 GK, 131..150 English
        assertTrue(paper.subList(0, 100).all { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING })
        assertTrue(paper.subList(100, 120).all { it.subject == BhelSubjects.REASONING })
        assertTrue(paper.subList(120, 130).all { it.subject == BhelSubjects.GENERAL_KNOWLEDGE })
        assertTrue(paper.subList(130, 150).all { it.subject == BhelSubjects.ENGLISH })
    }

    @Test
    fun topicWiseAndMixedBlueprints_assembleValidPapers() {
        val allBlueprints = BhelSeedContent.mockTestBlueprints
        val topicBlueprints = allBlueprints.filter { it.category == MockTestCategory.TOPIC_TEST }
        val mixedBlueprints = allBlueprints.filter { it.category == MockTestCategory.MIXED_TEST }

        assertTrue("Expected at least 14 topic-wise tests (11 EE + 3 General)", topicBlueprints.size >= 14)
        assertTrue("Expected at least 3 mixed subject tests", mixedBlueprints.size >= 3)

        allBlueprints.forEach { bp ->
            val paper = ExamScoringEngine.buildExamPaper(bp, BhelSeedContent.questionBank)
            assertEquals("Blueprint ${bp.id} assembled wrong count", bp.questionCount, paper.size)
            assertEquals("Blueprint ${bp.id} has duplicate questions", paper.size, paper.map { it.id }.toSet().size)
            if (bp.topicIdFilter != null) {
                assertTrue(
                    "Blueprint ${bp.id} leaked questions from another topic",
                    paper.all { it.topicId == bp.topicIdFilter }
                )
            }
        }
    }

    @Test
    fun evaluate_allCorrect_givesFull150WithZeroNegative() {
        val fullBlueprint = BhelSeedContent.mockTestBlueprints.first { it.id == "full_bhel_150" }
        val paper = ExamScoringEngine.buildExamPaper(fullBlueprint, BhelSeedContent.questionBank)
        val answers = paper.associate { it.id to it.correctIndex }

        val report = ExamScoringEngine.evaluate(paper, answers)
        assertEquals(150, report.totalQuestions)
        assertEquals(150, report.correctCount)
        assertEquals(0, report.incorrectCount)
        assertEquals(0, report.unansweredCount)
        assertEquals(150, report.attemptedCount)
        assertEquals(150.0f, report.positiveMarks, 0.001f)
        assertEquals(0.0f, report.negativeMarksDeducted, 0.001f)
        assertEquals(150.0f, report.netScore, 0.001f)
        assertEquals(150.0f, report.maxScore, 0.001f)
        assertEquals(100, report.accuracyPercent)
        assertTrue(report.wrongTopicIds.isEmpty())
    }

    @Test
    fun evaluate_allIncorrect_allowsNegativeNetScore() {
        val fullBlueprint = BhelSeedContent.mockTestBlueprints.first { it.id == "full_bhel_150" }
        val paper = ExamScoringEngine.buildExamPaper(fullBlueprint, BhelSeedContent.questionBank)
        val answers = paper.associate { it.id to ((it.correctIndex + 1) % 4) }

        val report = ExamScoringEngine.evaluate(paper, answers)
        assertEquals(0, report.correctCount)
        assertEquals(150, report.incorrectCount)
        assertEquals(0, report.unansweredCount)
        assertEquals(0.0f, report.positiveMarks, 0.001f)
        assertEquals(37.5f, report.negativeMarksDeducted, 0.001f)
        assertEquals(-37.5f, report.netScore, 0.001f)
        assertEquals(0, report.accuracyPercent)
    }

    @Test
    fun evaluate_allUnanswered_givesZeroScoreAndZeroNegative() {
        val fullBlueprint = BhelSeedContent.mockTestBlueprints.first { it.id == "full_bhel_150" }
        val paper = ExamScoringEngine.buildExamPaper(fullBlueprint, BhelSeedContent.questionBank)

        val report = ExamScoringEngine.evaluate(paper, emptyMap())
        assertEquals(0, report.correctCount)
        assertEquals(0, report.incorrectCount)
        assertEquals(150, report.unansweredCount)
        assertEquals(0, report.attemptedCount)
        assertEquals(0.0f, report.positiveMarks, 0.001f)
        assertEquals(0.0f, report.negativeMarksDeducted, 0.001f)
        assertEquals(0.0f, report.netScore, 0.001f)
        assertEquals(0, report.accuracyPercent)
    }

    @Test
    fun evaluate_mixedAttempt_calculatesExactQuarterMarksAndSectionBreakdowns() {
        val fullBlueprint = BhelSeedContent.mockTestBlueprints.first { it.id == "full_bhel_150" }
        val paper = ExamScoringEngine.buildExamPaper(fullBlueprint, BhelSeedContent.questionBank)

        // 92 correct, 28 incorrect, 30 unanswered across sections:
        // EE (0..99): 62 correct, 18 wrong, 20 skipped -> 62 - 4.5 = 57.50
        // Reasoning (100..119): 12 correct, 4 wrong, 4 skipped -> 12 - 1.0 = 11.00
        // GK (120..129): 6 correct, 2 wrong, 2 skipped -> 6 - 0.5 = 5.50
        // English (130..149): 12 correct, 4 wrong, 4 skipped -> 12 - 1.0 = 11.00
        // Total: 92 correct, 28 wrong, 30 skipped -> +92.00 - 7.00 = 85.00; accuracy = round(92/120*100) = 77%
        val answers = mutableMapOf<String, Int>()
        fun fillSection(start: Int, correct: Int, wrong: Int) {
            for (i in 0 until correct) {
                val q = paper[start + i]
                answers[q.id] = q.correctIndex
            }
            for (i in correct until correct + wrong) {
                val q = paper[start + i]
                answers[q.id] = (q.correctIndex + 1) % 4
            }
        }
        fillSection(0, 62, 18)
        fillSection(100, 12, 4)
        fillSection(120, 6, 2)
        fillSection(130, 12, 4)

        val report = ExamScoringEngine.evaluate(paper, answers)
        assertEquals(92, report.correctCount)
        assertEquals(28, report.incorrectCount)
        assertEquals(30, report.unansweredCount)
        assertEquals(120, report.attemptedCount)
        assertEquals(92.0f, report.positiveMarks, 0.001f)
        assertEquals(7.0f, report.negativeMarksDeducted, 0.001f)
        assertEquals(85.0f, report.netScore, 0.001f)
        assertEquals(77, report.accuracyPercent)

        assertEquals(4, report.sectionBreakdowns.size)
        val eeSec = report.sectionBreakdowns[0]
        assertEquals(BhelSubjects.ELECTRICAL_ENGINEERING, eeSec.subject)
        assertEquals(57.5f, eeSec.netScore, 0.001f)
        assertEquals(4.5f, eeSec.negativeMarksDeducted, 0.001f)

        val reasSec = report.sectionBreakdowns[1]
        assertEquals(11.0f, reasSec.netScore, 0.001f)

        val gkSec = report.sectionBreakdowns[2]
        assertEquals(5.5f, gkSec.netScore, 0.001f)

        val engSec = report.sectionBreakdowns[3]
        assertEquals(11.0f, engSec.netScore, 0.001f)

        // Section totals must sum cleanly to overall totals
        assertEquals(report.correctCount, report.sectionBreakdowns.sumOf { it.correctCount })
        assertEquals(report.incorrectCount, report.sectionBreakdowns.sumOf { it.incorrectCount })
        assertEquals(report.unansweredCount, report.sectionBreakdowns.sumOf { it.unansweredCount })
        val sumSectionNet = report.sectionBreakdowns.fold(0f) { acc, s -> acc + s.netScore }
        assertEquals(report.netScore, sumSectionNet, 0.001f)
    }

    @Test
    fun evaluate_quarterMarkFractionalEdgeCases() {
        val sample = BhelSeedContent.questionBank.take(3)
        // 1 correct, 1 wrong, 1 skipped => +1.0 - 0.25 = +0.75
        val r1 = ExamScoringEngine.evaluate(
            questions = sample,
            answers = mapOf(
                sample[0].id to sample[0].correctIndex,
                sample[1].id to ((sample[1].correctIndex + 1) % 4)
            )
        )
        assertEquals(0.75f, r1.netScore, 0.001f)
        assertEquals(0.25f, r1.negativeMarksDeducted, 0.001f)
        assertEquals(50, r1.accuracyPercent)

        // 0 correct, 3 wrong => -0.75
        val r2 = ExamScoringEngine.evaluate(
            questions = sample,
            answers = sample.associate { it.id to ((it.correctIndex + 1) % 4) }
        )
        assertEquals(-0.75f, r2.netScore, 0.001f)
        assertEquals(0.75f, r2.negativeMarksDeducted, 0.001f)
        assertEquals(0, r2.accuracyPercent)
    }

    @Test
    fun snapshotSerialization_roundTripsQuestionsAnswersAndReviewFlags() {
        val sampleIds = listOf("ee_q001", "reas_q01", "gk_q01", "eng_q01")
        val sampleAnswers = mapOf("ee_q001" to 2, "reas_q01" to 0, "eng_q01" to 3)
        val sampleMarked = setOf("reas_q01", "gk_q01")

        val serIds = ExamScoringEngine.serializeIdList(sampleIds)
        val serAns = ExamScoringEngine.serializeAnswers(sampleAnswers)
        val serMarked = ExamScoringEngine.serializeIdList(sampleMarked)

        assertEquals(sampleIds, ExamScoringEngine.deserializeIdList(serIds))
        assertEquals(sampleAnswers, ExamScoringEngine.deserializeAnswers(serAns))
        assertEquals(sampleMarked, ExamScoringEngine.deserializeIdList(serMarked).toSet())
    }

    @Test
    fun formatExamClock_handles120MinuteCountdown() {
        assertEquals("02:00:00", BhelPrepViewModel.formatExamClock(7200))
        assertEquals("01:59:59", BhelPrepViewModel.formatExamClock(7199))
        assertEquals("59:59", BhelPrepViewModel.formatExamClock(3599))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(0))
        assertEquals("00:00", BhelPrepViewModel.formatExamClock(-5))
    }
}
