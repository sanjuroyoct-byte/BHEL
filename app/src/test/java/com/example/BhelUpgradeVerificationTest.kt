package com.example

import com.example.data.exam.ExamScoringEngine
import com.example.data.exam.TopicTestPapersRepository
import com.example.data.learning.EasyExamNotesRepository
import com.example.data.learning.LearningContentEngine
import com.example.data.learning.NumericalTier
import com.example.data.model.BhelSubjects
import com.example.data.planner.SprintScheduleRepository
import com.example.data.planner.StudyPlannerEngine
import com.example.data.previouspaper.OfficialPaper2025Repository
import com.example.data.previouspaper.OfficialPaperSection
import com.example.data.seed.BhelSeedContent
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BhelUpgradeVerificationTest {

    @Test
    fun official2025Paper_containsAll150AuthenticQuestionsAndValidKeys() {
        val all = OfficialPaper2025Repository.allQuestions
        assertEquals("Official 11 Apr 2025 Shift 1 paper must have 150 questions", 150, all.size)
        assertEquals("All 150 official questions must have unique IDs", 150, all.map { it.id }.toSet().size)

        val tech = all.filter { it.section == OfficialPaperSection.TECHNICAL }
        val reas = all.filter { it.section == OfficialPaperSection.REASONING }
        val gk = all.filter { it.section == OfficialPaperSection.GENERAL_KNOWLEDGE }
        val eng = all.filter { it.section == OfficialPaperSection.GENERAL_ENGLISH }

        assertEquals(100, tech.size)
        assertEquals(20, reas.size)
        assertEquals(10, gk.size)
        assertEquals(20, eng.size)

        all.forEach { q ->
            assertTrue("Question ${q.id} stem must not be blank", q.questionText.isNotBlank())
            assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
            assertTrue(
                "Question ${q.id} officialCorrectIndex ${q.officialCorrectIndex} out of bounds",
                q.officialCorrectIndex in q.options.indices
            )
            assertTrue("Question ${q.id} explanation must not be blank", q.detailedSolution.isNotBlank())
            assertTrue("Question ${q.id} conceptTested must not be blank", q.conceptTested.isNotBlank())
            assertTrue("Question ${q.id} commonTrap must not be blank", q.commonTrap.isNotBlank())
        }

        val summary = OfficialPaper2025Repository.analysisSummary
        assertEquals(150, summary.totalQuestions)
        assertEquals(100, summary.technicalTopicDistribution.sumOf { it.questionCount })
        assertEquals(150, OfficialPaper2025Repository.practiceQuestionsForMock.size)
    }

    @Test
    fun official2025Paper_transparentlyFlagsClippedSourceItemsAndSupportsSearch() {
        val flagged = OfficialPaper2025Repository.allQuestions.filter { it.needsVerification }
        val flaggedIds = flagged.map { it.officialQuestionId }.toSet()
        assertTrue("Tech Q.6 (44100979850) must be transparently flagged", "44100979850" in flaggedIds)
        assertTrue("Reas Q.11 (44100944912) must be transparently flagged", "44100944912" in flaggedIds)
        flagged.forEach { q ->
            assertTrue("Flagged item ${q.id} must carry a verificationNote", q.verificationNote.isNotBlank())
        }

        val kelvinMatches = OfficialPaper2025Repository.searchAndFilter(query = "Kelvin")
        assertTrue("Search for Kelvin must find Q.82", kelvinMatches.any { it.officialQuestionId == "44100958500" })

        val numericalTech = OfficialPaper2025Repository.searchAndFilter(
            section = OfficialPaperSection.TECHNICAL,
            numericalOnly = true
        )
        val theoreticalTech = OfficialPaper2025Repository.searchAndFilter(
            section = OfficialPaperSection.TECHNICAL,
            numericalOnly = false
        )
        assertEquals(12, numericalTech.size)
        assertEquals(88, theoreticalTech.size)
        assertTrue(numericalTech.all { it.isNumerical && it.section == OfficialPaperSection.TECHNICAL })
    }

    @Test
    fun module1BasicElectrical_allNineOfficialSubtopicsHaveFull15PartGoldLessons() {
        val topic1 = OfficialSyllabusSeed.officialTopics.first { it.id == "ee_01_basic_ee" }
        val subtopics = OfficialSyllabusSeed.officialSubtopics.filter { it.topicId == "ee_01_basic_ee" }
        assertEquals("Basic Electrical Engineering must have all 9 official subtopics", 9, subtopics.size)

        subtopics.forEach { sub ->
            assertTrue(
                "Subtopic ${sub.id} must be flagged as Gold Standard",
                LearningContentEngine.isGoldStandardSubtopic(sub.id)
            )
            val lesson = LearningContentEngine.getLessonForSubtopic(sub, topic1)
            assertTrue("Lesson ${sub.id} must have isGoldStandard=true", lesson.isGoldStandard)
            assertTrue("Part 1 prerequisites missing in ${sub.id}", lesson.prerequisites.isNotEmpty())
            assertTrue("Part 2 definition missing in ${sub.id}", lesson.exactDefinition.isNotBlank())
            assertTrue("Part 3 physical meaning missing in ${sub.id}", lesson.physicalMeaningAndPrinciple.isNotBlank())
            assertTrue("Part 4 detailed concept missing in ${sub.id}", lesson.detailedExplanation.isNotEmpty())
            assertTrue("Part 6 derivations missing in ${sub.id}", lesson.equationsAndDerivations.isNotEmpty())
            assertTrue("Part 7 symbol SI units missing in ${sub.id}", lesson.formulas.all { it.symbolsAndUnits.isNotBlank() } && lesson.formulas.isNotEmpty())
            assertTrue("Part 8 assumptions/limitations missing in ${sub.id}", lesson.assumptionsAndLimitations.isNotEmpty())

            val tiers = lesson.solvedNumericals.map { it.difficultyTier }.toSet()
            assertTrue("Part 9 must include EASY numerical in ${sub.id}", NumericalTier.EASY in tiers)
            assertTrue("Part 9 must include MODERATE numerical in ${sub.id}", NumericalTier.MODERATE in tiers)
            assertTrue("Part 9 must include DIFFICULT numerical in ${sub.id}", NumericalTier.DIFFICULT in tiers)

            assertTrue("Part 10 applications missing in ${sub.id}", lesson.practicalApplications.isNotEmpty())
            assertTrue("Part 11 comparisons missing in ${sub.id}", lesson.comparisons.isNotEmpty())
            assertTrue("Part 12 exam facts/traps missing in ${sub.id}", lesson.bhelFactsAndTraps.isNotEmpty())
            assertTrue("Part 13 formula sheet missing in ${sub.id}", lesson.formulaRevisionSheet.isNotEmpty())
            assertTrue("Part 14 concept test MCQs missing in ${sub.id}", lesson.conceptTestMcqs.size >= 3)
            assertTrue("Part 15 BHEL-level MCQs missing in ${sub.id}", lesson.bhelLevelMcqs.size >= 3)

            (lesson.conceptTestMcqs + lesson.bhelLevelMcqs).forEach { mcq ->
                assertEquals("MCQ ${mcq.id} must have 4 options", 4, mcq.options.size)
                assertTrue("MCQ ${mcq.id} correctIndex out of range", mcq.correctIndex in mcq.options.indices)
                assertTrue("MCQ ${mcq.id} explanation blank", mcq.explanation.isNotBlank())
                assertTrue("MCQ ${mcq.id} misunderstandingNote blank", mcq.misunderstandingNote.isNotBlank())
                assertTrue("MCQ ${mcq.id} alternativeExplanation blank", mcq.alternativeExplanation.isNotBlank())
            }
        }
    }

    @Test
    fun dailyAllocationAndConfigurableExamScoring_followExactFormulas() {
        val alloc8h = StudyPlannerEngine.computeDailyAllocation(480)
        assertEquals(240, alloc8h.techConceptMinutes)
        assertEquals(120, alloc8h.techPracticeMinutes)
        assertEquals(60, alloc8h.nonTechMinutes)
        assertEquals(60, alloc8h.revisionAndMistakeMinutes)
        assertEquals(480, alloc8h.totalStudyMinutes)
        assertFalse(alloc8h.recommendedBreaksNote.isBlank())

        val sampleQs = BhelSeedContent.questionBank
            .filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
            .take(4)
        val answers = mapOf(
            sampleQs[0].id to sampleQs[0].correctIndex,
            sampleQs[1].id to sampleQs[1].correctIndex,
            sampleQs[2].id to ((sampleQs[2].correctIndex + 1) % 4)
        )

        val defaultReport = ExamScoringEngine.evaluate(sampleQs, answers, positiveMark = 1.0f, negativeMark = 0.25f)
        assertEquals(1.75f, defaultReport.netScore, 0.001f)

        val customReport = ExamScoringEngine.evaluate(sampleQs, answers, positiveMark = 2.0f, negativeMark = 0.5f)
        assertEquals(3.5f, customReport.netScore, 0.001f)
        assertEquals(8.0f, customReport.maxScore, 0.001f)
    }

    @Test
    fun easyExamNotes_coverAll11ElectricalModulesAndAllElectricalSubtopics() {
        val topicsById = OfficialSyllabusSeed.officialTopics.associateBy { it.id }
        val eeSubtopics = OfficialSyllabusSeed.officialSubtopics.filter {
            it.subject == BhelSubjects.ELECTRICAL_ENGINEERING
        }
        assertTrue("Expected at least 100 Electrical subtopics", eeSubtopics.size >= 100)

        eeSubtopics.forEach { sub ->
            val topic = topicsById.getValue(sub.topicId)
            val sheet = EasyExamNotesRepository.getEasyNoteForSubtopic(sub, topic)
            assertTrue("Easy Exam Notes missing for ${sub.id}", sheet != null)
            assertTrue("Easy Exam Notes sections empty for ${sub.id}", sheet!!.sections.isNotEmpty())
            assertTrue("Easy Exam Notes examTraps empty for ${sub.id}", sheet.examTraps.isNotEmpty())
        }

        assertEquals(15, EasyExamNotesRepository.masterFormulaSheet.size)
        assertTrue(EasyExamNotesRepository.examDayStrategy.size >= 5)
        assertTrue(EasyExamNotesRepository.thirtyDayPlan.isNotEmpty())
    }

    @Test
    fun stFilteredDcMachinesAndTransformers_coverAllSixChaptersWithTablesAndMcqs() {
        val machinesTopic = OfficialSyllabusSeed.officialTopics.first { it.id == "ee_05_machines" }
        val targetIds = listOf(
            "ee_05_machines_sub_1",
            "ee_05_machines_sub_2",
            "ee_05_machines_sub_3",
            "ee_05_machines_sub_4",
            "ee_05_machines_sub_5",
            "ee_05_machines_sub_6"
        )
        val subtopicsById = OfficialSyllabusSeed.officialSubtopics.associateBy { it.id }

        targetIds.forEach { subId ->
            val sub = subtopicsById.getValue(subId)
            val sheet = EasyExamNotesRepository.getEasyNoteForSubtopic(sub, machinesTopic)
            assertTrue("ST-filtered Easy Exam Notes missing for $subId", sheet != null)
            assertTrue("Sections must be >= 3 for $subId", sheet!!.sections.size >= 3)
            assertTrue("Comparison tables missing for $subId", sheet.tables.isNotEmpty())
            assertTrue("Exam traps missing for $subId", sheet.examTraps.size >= 3)
            assertTrue("Quick checks missing for $subId", sheet.quickChecks.size >= 3)
            assertTrue("Curated practice MCQs missing for $subId", sheet.practiceMcqs.size >= 4)
            sheet.practiceMcqs.forEach { mcq ->
                assertEquals("MCQ ${mcq.id} must have 4 options", 4, mcq.options.size)
                assertTrue("MCQ ${mcq.id} correctIndex out of bounds", mcq.correctIndex in mcq.options.indices)
                assertTrue("MCQ ${mcq.id} explanation blank", mcq.explanation.isNotBlank())
            }
        }
    }

    @Test
    fun allTenTopicTests_containTwo30McqPapersEachWithValidKeysAndScoring() {
        val papers = TopicTestPapersRepository.papers
        assertEquals("Expected 20 papers (10 topics × 2 papers)", 20, papers.size)
        assertEquals(600, TopicTestPapersRepository.allQuestions.size)
        assertEquals(
            "All 600 topic test questions must have unique IDs",
            600,
            TopicTestPapersRepository.allQuestions.map { it.id }.toSet().size
        )

        val groups = papers.groupBy { it.topicGroupId }
        assertEquals("Expected 10 distinct topic groups", 10, groups.size)
        groups.forEach { (groupId, groupPapers) ->
            assertEquals("Topic group $groupId must have exactly 2 papers", 2, groupPapers.size)
        }

        papers.forEach { paper ->
            assertEquals(25, paper.defaultDurationMinutes)
            assertEquals(30, paper.questions.size)
            paper.questions.forEach { q ->
                assertTrue("Question ${q.id} must not be blank", q.question.isNotBlank())
                assertEquals("Question ${q.id} must have 4 options", 4, q.options.size)
                assertTrue("Question ${q.id} correctIndex out of bounds", q.correctIndex in 0..3)
                assertTrue("Question ${q.id} explanation must not be blank", q.explanation.isNotBlank())
            }
        }

        val p1 = papers[0]
        val sampleAnswers = mapOf(
            p1.questions[0].id to p1.questions[0].correctIndex,
            p1.questions[1].id to ((p1.questions[1].correctIndex + 1) % 4)
        )
        val report = ExamScoringEngine.evaluate(
            questions = p1.questions,
            answers = sampleAnswers,
            positiveMark = 1.0f,
            negativeMark = 0.25f
        )
        assertEquals(30, report.totalQuestions)
        assertEquals(1, report.correctCount)
        assertEquals(1, report.incorrectCount)
        assertEquals(28, report.unansweredCount)
        assertEquals(0.75f, report.netScore, 0.001f)
    }

    @Test
    fun fortyDaySprintSchedule_containsAll11RowsAndValidSyllabusAndTestLinks() {
        val rows = SprintScheduleRepository.scheduleRows
        assertEquals("40-Day Sprint Plan must contain all 11 rows", 11, rows.size)
        assertEquals(11, rows.map { it.id }.toSet().size)
        assertEquals("Dec 18 – Dec 19", rows.first().dateRange)
        assertEquals("Jan 16 – Jan 27", rows.last().dateRange)

        val validTopicIds = OfficialSyllabusSeed.officialTopics.map { it.id }.toSet()
        val validSubtopicIds = OfficialSyllabusSeed.officialSubtopics.map { it.id }.toSet()
        val validTestGroups = TopicTestPapersRepository.papers.map { it.topicGroupId }.toSet()

        rows.forEach { row ->
            assertTrue("Row ${row.id} invalid topicId ${row.linkedTopicId}", row.linkedTopicId in validTopicIds)
            row.linkedSubtopicId?.let { subId ->
                assertTrue("Row ${row.id} invalid subtopicId $subId", subId in validSubtopicIds)
            }
            row.linkedTestGroupId?.let { groupId ->
                assertTrue("Row ${row.id} invalid testGroupId $groupId", groupId in validTestGroups)
            }
        }

        assertEquals(6, SprintScheduleRepository.weightageSnapshot.size)
        assertEquals(4, SprintScheduleRepository.dailyExecutionRules.size)
    }
}
