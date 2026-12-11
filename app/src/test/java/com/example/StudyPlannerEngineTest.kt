package com.example

import com.example.data.model.BhelSubjects
import com.example.data.model.PlannerRevisionStatus
import com.example.data.model.PlannerTaskType
import com.example.data.planner.StudyPlannerEngine
import com.example.data.seed.OfficialSyllabusSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyPlannerEngineTest {

    private val topics = OfficialSyllabusSeed.officialTopics
    private val subtopics = OfficialSyllabusSeed.officialSubtopics

    @Test
    fun `generated timetable covers 100 percent of uploaded syllabus subtopics and never auto-completes`() {
        val tasks = StudyPlannerEngine.generateFullTimetable(
            topics = topics,
            subtopics = subtopics,
            dailyMinutes = 480
        )

        val scheduledCoreSubtopicIds = tasks
            .filter { it.typeEnum == PlannerTaskType.CORE_STUDY }
            .map { it.subtopicId }
            .toSet()

        assertEquals(subtopics.size, scheduledCoreSubtopicIds.size)
        subtopics.forEach { sub ->
            assertTrue("Missing subtopic in timetable: ${sub.id}", sub.id in scheduledCoreSubtopicIds)
        }
        assertTrue("No task may be auto-marked complete", tasks.none { it.isCompleted })
    }

    @Test
    fun `beginner timetable starts with Basic Electrical Engineering and matches 8-hour daily target`() {
        val tasks = StudyPlannerEngine.generateFullTimetable(
            topics = topics,
            subtopics = subtopics,
            dailyMinutes = 480
        )

        val day1Tasks = tasks.filter { it.dayNumber == 1 }.sortedBy { it.sortOrder }
        assertTrue(day1Tasks.isNotEmpty())
        assertEquals(BhelSubjects.ELECTRICAL_ENGINEERING, day1Tasks.first().subject)
        assertEquals("ee_01_basic_ee", day1Tasks.first().topicId)
        assertEquals(480, day1Tasks.sumOf { it.durationMinutes })

        // Every 7th day is a Weekly Test + Spaced Revision day
        val day7Tasks = tasks.filter { it.dayNumber == 7 }
        assertTrue("Day 7 must include a Weekly Test", day7Tasks.any { it.typeEnum == PlannerTaskType.WEEKLY_TEST })
        assertTrue("Day 7 must include Spaced Revision", day7Tasks.any { it.typeEnum == PlannerTaskType.SPACED_REVISION })
        assertEquals(480, day7Tasks.sumOf { it.durationMinutes })
    }

    @Test
    fun `editing daily study time rebalances remaining days while preserving completed tasks`() {
        val initial = StudyPlannerEngine.generateFullTimetable(topics, subtopics, dailyMinutes = 480)
        // Manually mark Day 1 completed
        val withDay1Done = initial.map { if (it.dayNumber == 1) it.copy(isCompleted = true) else it }

        val rebalanced = StudyPlannerEngine.rebalanceForDailyMinutes(
            existingTasks = withDay1Done,
            topics = topics,
            subtopics = subtopics,
            newDailyMinutes = 360, // 6 hours
            currentStudyDay = 2
        )

        val day1After = rebalanced.filter { it.dayNumber == 1 }
        assertTrue("Completed Day 1 tasks must remain completed", day1After.all { it.isCompleted })

        val day2After = rebalanced.filter { it.dayNumber == 2 }
        assertEquals(360, day2After.sumOf { it.durationMinutes })
        assertTrue("Rebalanced future tasks must never be auto-completed", day2After.none { it.isCompleted })

        // Still covers all 169 subtopics across completed + uncompleted core study tasks
        val allCoreSubIds = rebalanced.filter { it.typeEnum == PlannerTaskType.CORE_STUDY }.map { it.subtopicId }.toSet()
        assertEquals(subtopics.size, allCoreSubIds.size)
    }

    @Test
    fun `missed-day rescheduling shifts unfinished earlier tasks forward without losing subtopics`() {
        val initial = StudyPlannerEngine.generateFullTimetable(topics, subtopics, dailyMinutes = 480)
        // Suppose student completed Day 1, missed Day 2, and today is Day 3
        val partial = initial.map { if (it.dayNumber == 1) it.copy(isCompleted = true) else it }
        val day2OriginalIds = partial.filter { it.dayNumber == 2 }.map { it.id }.toSet()

        val rescheduled = StudyPlannerEngine.rescheduleMissedTasks(
            existingTasks = partial,
            currentStudyDay = 3
        )

        // No uncompleted tasks remain on Day < 3
        assertFalse(rescheduled.any { !it.isCompleted && it.dayNumber < 3 })

        // Former Day 2 tasks are now on Day 3 and flagged as rescheduled
        val movedToDay3 = rescheduled.filter { it.id in day2OriginalIds }
        assertTrue(movedToDay3.all { it.dayNumber == 3 && it.isRescheduled && !it.isCompleted })

        // All 169 syllabus subtopics still preserved
        val allCoreSubIds = rescheduled.filter { it.typeEnum == PlannerTaskType.CORE_STUDY }.map { it.subtopicId }.toSet()
        assertEquals(subtopics.size, allCoreSubIds.size)
    }

    @Test
    fun `auto weak-topic revision schedules idempotently and never marks complete`() {
        val initial = StudyPlannerEngine.generateFullTimetable(topics, subtopics, dailyMinutes = 480)
        val weakTopic = topics.first { it.id == "ee_05_machines" }
        val weakSub = subtopics.first { it.topicId == weakTopic.id }

        val created = StudyPlannerEngine.createAutoWeakRevisionTask(
            topic = weakTopic,
            subtopic = weakSub,
            targetDay = 2,
            existingTasks = initial
        )
        assertNotNull(created)
        assertEquals(PlannerTaskType.WEAK_REVISION, created!!.typeEnum)
        assertEquals(PlannerRevisionStatus.WEAK_REVISION, created.revisionStatusEnum)
        assertFalse(created.isCompleted)

        // Calling again should not create a duplicate open weak revision task
        val duplicate = StudyPlannerEngine.createAutoWeakRevisionTask(
            topic = weakTopic,
            subtopic = weakSub,
            targetDay = 2,
            existingTasks = initial + created
        )
        assertNull(duplicate)
    }
}
