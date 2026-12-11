package com.example

import com.example.data.mastery.TopicMasteryEngine
import com.example.data.model.AiTeacherProgressEntity
import com.example.data.model.AiWeakConceptEntity
import com.example.data.model.BhelSubjects
import com.example.data.model.PracticeAttemptEntity
import com.example.data.pathway.BeginnerToBhelPathwayCatalog
import com.example.data.pathway.BeginnerToBhelPathwayEngine
import com.example.data.pathway.DailyWorkloadKind
import com.example.data.pathway.PathwayRecommendationReason
import com.example.data.pathway.PathwayStage
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BeginnerToBhelPathwayEngineTest {

    private val officialTopics = OfficialSyllabusSeed.officialTopics
    private val officialSubtopics = OfficialSyllabusSeed.officialSubtopics
    private val electricalTopics = officialTopics.filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }
    private val electricalSubtopics = officialSubtopics.filter { it.subject == BhelSubjects.ELECTRICAL_ENGINEERING }

    @Test
    fun catalog_coversAll11OfficialElectricalTopicsAndAll122SubtopicsWithZeroSkipsOrDuplicates() {
        val catalogTopics = BeginnerToBhelPathwayCatalog.orderedElectricalTopics
        assertEquals("Must cover all 11 Electrical Engineering topics", 11, catalogTopics.size)

        val officialTopicIds = electricalTopics.map { it.id }.toSet()
        val catalogTopicIds = catalogTopics.map { it.topicId }.toSet()
        assertEquals("Every official Electrical topic must appear in the pathway", officialTopicIds, catalogTopicIds)

        // Strict sequential pathwayOrder 1..11
        assertEquals((1..11).toList(), catalogTopics.map { it.pathwayOrder })

        val allCatalogLessons = catalogTopics.flatMap { it.lessons }
        assertEquals("Must cover all 122 official Electrical subtopics", 122, allCatalogLessons.size)
        assertEquals("No duplicate subtopic IDs allowed in pathway", 122, allCatalogLessons.map { it.subtopicId }.toSet().size)

        val officialSubIds = electricalSubtopics.map { it.id }.toSet()
        val catalogSubIds = allCatalogLessons.map { it.subtopicId }.toSet()
        assertEquals("Every single official Electrical subtopic must be covered", officialSubIds, catalogSubIds)
    }

    @Test
    fun everyTopic_hasBeginnerIntermediateAndExamStages_prerequisites_formulas_andNumericals() {
        for (topicSpec in BeginnerToBhelPathwayCatalog.orderedElectricalTopics) {
            assertTrue(
                "Topic ${topicSpec.topicId} must identify concepts to understand first",
                topicSpec.mustUnderstandFirstConcepts.isNotEmpty()
            )
            assertTrue(
                "Topic ${topicSpec.topicId} must include formula revision highlight",
                topicSpec.formulaRevisionHighlight.isNotBlank()
            )
            assertTrue(
                "Topic ${topicSpec.topicId} must include numerical practice highlight",
                topicSpec.numericalPracticeHighlight.isNotBlank()
            )

            val stagesPresent = topicSpec.lessons.map { it.stage }.toSet()
            assertEquals(
                "Topic ${topicSpec.topicId} must contain Beginner, Intermediate, and Exam-Level stages",
                PathwayStage.entries.toSet(),
                stagesPresent
            )

            // Lesson ordering within each topic must be contiguous 1..N and non-decreasing in stage difficulty
            val ordered = topicSpec.lessons.sortedBy { it.lessonOrderInTopic }
            assertEquals((1..ordered.size).toList(), ordered.map { it.lessonOrderInTopic })

            var maxStageSeen = 1
            for (lesson in ordered) {
                assertTrue(
                    "Stage order must progress Beginner->Intermediate->Exam in ${topicSpec.topicId}",
                    lesson.stage.order >= maxStageSeen
                )
                maxStageSeen = lesson.stage.order
                assertTrue("Lesson ${lesson.subtopicId} must be bite-sized (20..60 min)", lesson.estimatedMinutes in 20..60)
                assertTrue("Lesson ${lesson.subtopicId} must list prerequisite concepts", lesson.mustUnderstandFirst.isNotEmpty())
                assertTrue("Lesson ${lesson.subtopicId} must include formula revision", lesson.formulaRevisionFocus.isNotBlank())
                assertTrue("Lesson ${lesson.subtopicId} must include numerical practice", lesson.numericalPracticeFocus.isNotBlank())
            }
        }
    }

    @Test
    fun prerequisiteGraph_isValidAndStrictlyAcyclic() {
        val allLessons = BeginnerToBhelPathwayCatalog.orderedElectricalTopics.flatMap { it.lessons }
        val byId = allLessons.associateBy { it.subtopicId }
        val topicOrderById = BeginnerToBhelPathwayCatalog.orderedElectricalTopics.associate { it.topicId to it.pathwayOrder }

        // Topic prerequisites must point to strictly earlier topics in pathway order
        for (topicSpec in BeginnerToBhelPathwayCatalog.orderedElectricalTopics) {
            for (prereqTopicId in topicSpec.prerequisiteTopicIds) {
                val prereqOrder = requireNotNull(topicOrderById[prereqTopicId]) {
                    "Unknown prerequisite topic $prereqTopicId"
                }
                assertTrue(
                    "Topic ${topicSpec.topicId} prereq $prereqTopicId must appear earlier in pathway",
                    prereqOrder < topicSpec.pathwayOrder
                )
            }
        }

        // Lesson DAG cycle detection (DFS 3-color)
        val state = mutableMapOf<String, Int>() // 0=unvisited, 1=visiting, 2=done
        fun dfs(id: String) {
            state[id] = 1
            val lesson = requireNotNull(byId[id]) { "Unknown prerequisite lesson $id" }
            for (prereq in lesson.prerequisiteSubtopicIds) {
                assertTrue("Unknown prerequisite subtopic $prereq", prereq in byId)
                val s = state[prereq] ?: 0
                assertFalse("Cycle detected involving $id -> $prereq", s == 1)
                if (s == 0) dfs(prereq)
            }
            state[id] = 2
        }

        allLessons.forEach { if ((state[it.subtopicId] ?: 0) == 0) dfs(it.subtopicId) }
    }

    @Test
    fun dailyWorkload_staysManageableAcrossStudyHourProfiles_andIncludesFormulasAndNumericals() {
        val (subMastery, topicMastery, _) = TopicMasteryEngine.computeAll(
            topics = officialTopics,
            subtopics = officialSubtopics,
            aiProgressList = emptyList(),
            weakConcepts = emptyList(),
            practiceAttempts = emptyList()
        )

        for (dailyHours in listOf(4, 6, 8)) {
            val snapshot = BeginnerToBhelPathwayEngine.compute(
                topics = officialTopics,
                subtopics = officialSubtopics,
                subtopicMasteryById = subMastery,
                topicMasteryById = topicMastery,
                unresolvedWeakConcepts = emptyList(),
                practiceAttempts = emptyList(),
                dailyTargetMinutes = dailyHours * 60
            )
            val workload = requireNotNull(snapshot.dailyWorkload)
            assertTrue("Electrical workload must fit within student's daily time", workload.totalPlannedMinutes <= dailyHours * 60)
            assertTrue("Daily new lessons must be capped (<=4) to prevent overload", workload.newLessonsCount in 1..4)
            assertTrue("Must include formula revision block", workload.items.any { it.kind == DailyWorkloadKind.FORMULA_REVISION })
            assertTrue("Must include numerical practice block", workload.items.any { it.kind == DailyWorkloadKind.NUMERICAL_PRACTICE })
            assertTrue("Estimated days remaining should be positive", workload.estimatedDaysToFinishElectrical > 0)
        }
    }

    @Test
    fun adaptiveRecommendation_reactsToActualUnderstanding_weakConcepts_andSkippedPrerequisites() {
        val now = 1_760_000_000_000L

        // Case 1: Brand-new beginner -> recommends Topic 1 Lesson 1 (Basic terminology and their concept)
        val (m0, tm0, _) = TopicMasteryEngine.computeAll(officialTopics, officialSubtopics, emptyList(), emptyList(), emptyList(), now)
        val snap0 = BeginnerToBhelPathwayEngine.compute(officialTopics, officialSubtopics, m0, tm0, emptyList(), emptyList(), 480)
        assertEquals(PathwayRecommendationReason.NEXT_SEQUENTIAL_LESSON, snap0.recommendation?.reason)
        assertEquals("ee_01_basic_ee_sub_1", snap0.recommendation?.lesson?.subtopic?.id)

        // Case 2: Student skips ahead to Electrical Machines while Basic EE Electromagnetism is NOT started
        val skippedProgress = listOf(
            AiTeacherProgressEntity(
                subtopicId = "ee_05_machines_sub_1",
                topicId = "ee_05_machines",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                currentStep = 3,
                completedStepsCsv = "1,2",
                lastStudiedMillis = now
            )
        )
        val (mSkip, tmSkip, _) = TopicMasteryEngine.computeAll(officialTopics, officialSubtopics, skippedProgress, emptyList(), emptyList(), now)
        val snapSkip = BeginnerToBhelPathwayEngine.compute(officialTopics, officialSubtopics, mSkip, tmSkip, emptyList(), emptyList(), 480)
        assertEquals(PathwayRecommendationReason.FIX_PREREQUISITE, snapSkip.recommendation?.reason)
        assertEquals("ee_01_basic_ee_sub_6", snapSkip.recommendation?.lesson?.subtopic?.id)

        // Case 3: Student has an unresolved weak concept -> prioritizes fixing weak concept FIRST
        val weakConcept = AiWeakConceptEntity(
            id = "ee_01_basic_ee_sub_2__thevenin",
            subtopicId = "ee_01_basic_ee_sub_2",
            topicId = "ee_01_basic_ee",
            subject = BhelSubjects.ELECTRICAL_ENGINEERING,
            conceptTitle = "Thevenin Equivalent Resistance",
            mistakeSummary = "Forgot to short voltage sources",
            remedialTip = "Short independent V sources, open I sources",
            isResolved = false,
            lastUpdatedMillis = now
        )
        val (mWeak, tmWeak, _) = TopicMasteryEngine.computeAll(officialTopics, officialSubtopics, skippedProgress, listOf(weakConcept), emptyList(), now)
        val snapWeak = BeginnerToBhelPathwayEngine.compute(officialTopics, officialSubtopics, mWeak, tmWeak, listOf(weakConcept), emptyList(), 480)
        assertEquals(PathwayRecommendationReason.RECOVER_WEAK_CONCEPT, snapWeak.recommendation?.reason)
        assertEquals("ee_01_basic_ee_sub_2", snapWeak.recommendation?.lesson?.subtopic?.id)
        assertTrue(snapWeak.dailyWorkload?.items?.any { it.kind == DailyWorkloadKind.WEAK_RECOVERY } == true)

        // Case 4: Student completed Lesson 1 & passed Concept Test, ready for Mastery Test -> FINISH_IN_PROGRESS
        val inProg = listOf(
            AiTeacherProgressEntity(
                subtopicId = "ee_01_basic_ee_sub_1",
                topicId = "ee_01_basic_ee",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                currentStep = 10,
                completedStepsCsv = "1,2,3,4,5,6,7,8,9",
                lessonCompleted = true,
                conceptTestPassed = true,
                conceptTestBestScorePercent = 80,
                lastStudiedMillis = now
            )
        )
        val (mProg, tmProg, _) = TopicMasteryEngine.computeAll(officialTopics, officialSubtopics, inProg, emptyList(), emptyList(), now)
        val snapProg = BeginnerToBhelPathwayEngine.compute(officialTopics, officialSubtopics, mProg, tmProg, emptyList(), emptyList(), 480)
        assertEquals(PathwayRecommendationReason.FINISH_IN_PROGRESS, snapProg.recommendation?.reason)
        assertEquals("ee_01_basic_ee_sub_1", snapProg.recommendation?.lesson?.subtopic?.id)
        assertEquals(10, snapProg.recommendation?.targetAiStep)

        // Case 5: Low MCQ practice accuracy (<60% on >=3 attempts) in a topic -> reinforces that topic
        val poorAttempts = (1..4).map { idx ->
            PracticeAttemptEntity(
                id = idx,
                questionId = "q_ee_$idx",
                topicId = "ee_01_basic_ee",
                subject = BhelSubjects.ELECTRICAL_ENGINEERING,
                selectedOptionIndex = 0,
                isCorrect = idx == 1, // 25% accuracy
                dayKey = "2026-12-10",
                timestampMillis = now + idx
            )
        }
        val (mPoor, tmPoor, _) = TopicMasteryEngine.computeAll(officialTopics, officialSubtopics, emptyList(), emptyList(), poorAttempts, now)
        val snapPoor = BeginnerToBhelPathwayEngine.compute(officialTopics, officialSubtopics, mPoor, tmPoor, emptyList(), poorAttempts, 480)
        assertEquals(PathwayRecommendationReason.RECOVER_WEAK_CONCEPT, snapPoor.recommendation?.reason)
        assertNotNull(snapPoor.recommendation?.lesson)
        assertEquals("ee_01_basic_ee", snapPoor.recommendation?.lesson?.spec?.topicId)
    }
}
